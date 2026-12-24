package com.alquranicruqyahhealing.poralekha.infra

import java.io.DataInputStream
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory
import kotlin.math.hypot
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

/**
 * The launcher icon as files: an adaptive icon whose mark stays inside the safe zone (launchers
 * crop everything outside it to a circle, squircle or teardrop), a themed layer, and PNGs for
 * Android 7.x, which cannot draw adaptive icons.
 */
class LauncherIconTest {
    private val androidNs = "http://schemas.android.com/apk/res/android"

    private fun xml(file: File): Element =
        DocumentBuilderFactory.newInstance().apply { isNamespaceAware = true }.newDocumentBuilder().parse(file).documentElement

    private fun Element.android(name: String): String = getAttributeNS(androidNs, name)

    private fun Element.children(tag: String): List<Element> {
        val nodes = getElementsByTagName(tag)
        return (0 until nodes.length).map { nodes.item(it) as Element }
    }

    /** Every coordinate pair of a path that uses absolute M / L / C / Z commands only. */
    private fun points(pathData: String): List<Pair<Double, Double>> {
        assertFalse("relative or shorthand path commands are not checked: $pathData", Regex("[a-zHVSQTA]").containsMatchIn(pathData))
        return Regex("""(-?\d+(?:\.\d+)?),(-?\d+(?:\.\d+)?)""").findAll(pathData)
            .map { it.groupValues[1].toDouble() to it.groupValues[2].toDouble() }.toList()
    }

    @Test
    fun `both adaptive icons have a background, a foreground and a monochrome layer`() {
        for (name in listOf("ic_launcher", "ic_launcher_round")) {
            val icon = xml(RepoFiles.res("mipmap-anydpi-v26/$name.xml"))
            assertEquals("adaptive-icon", icon.tagName)
            assertEquals("@drawable/ic_launcher_background", icon.children("background").single().android("drawable"))
            assertEquals("@drawable/ic_launcher_foreground", icon.children("foreground").single().android("drawable"))
            assertEquals("@drawable/ic_launcher_monochrome", icon.children("monochrome").single().android("drawable"))
        }
    }

    @Test
    fun `the book mark stays inside the 66dp safe zone`() {
        for (name in listOf("ic_launcher_foreground", "ic_launcher_monochrome")) {
            val vector = xml(RepoFiles.res("drawable/$name.xml"))
            assertEquals("108dp", vector.android("width"))
            assertEquals("108dp", vector.android("height"))
            assertEquals(108.0, vector.android("viewportWidth").toDouble(), 0.0)
            assertEquals(108.0, vector.android("viewportHeight").toDouble(), 0.0)

            val paths = vector.children("path")
            assertTrue("$name has no paths", paths.isNotEmpty())
            // Control points bound a Bezier curve, so checking them is enough (and slightly strict).
            val all = paths.flatMap { points(it.android("pathData")) }
            assertTrue("$name is suspiciously simple", all.size > 20)
            val reach = all.maxOf { (x, y) -> hypot(x - 54.0, y - 54.0) }
            assertTrue("$name reaches $reach dp from the centre; the safe zone ends at 33", reach <= 33.0)
            // And it must not be a speck either: a mark under 40dp wide looks lost on a launcher.
            assertTrue(all.maxOf { it.first } - all.minOf { it.first } >= 40.0)
        }
    }

    @Test
    fun `the monochrome layer and the notification icon are pure white shapes`() {
        for (name in listOf("ic_launcher_monochrome", "ic_stat_poralekha")) {
            val paths = xml(RepoFiles.res("drawable/$name.xml")).children("path")
            assertTrue(paths.isNotEmpty())
            // The system keeps only the alpha channel of these; any colour would be lost.
            assertTrue("$name must use #FFFFFF only", paths.all { it.android("fillColor").equals("#FFFFFF", ignoreCase = true) })
        }
    }

    @Test
    fun `the notification icon is a 24dp vector that keeps a margin`() {
        val vector = xml(RepoFiles.res("drawable/ic_stat_poralekha.xml"))
        assertEquals("24dp", vector.android("width"))
        assertEquals("24dp", vector.android("height"))
        val all = vector.children("path").flatMap { points(it.android("pathData")) }
        assertTrue(all.all { (x, y) -> x in 1.0..23.0 && y in 1.0..23.0 })
    }

    @Test
    fun `the background is the brand gradient over the whole layer`() {
        val text = RepoFiles.res("drawable/ic_launcher_background.xml").readText()
        assertTrue("#15803D" in text && "#0E7490" in text)
        val path = xml(RepoFiles.res("drawable/ic_launcher_background.xml")).children("path").single()
        val corners = points(path.android("pathData")).toSet()
        assertEquals(setOf(0.0 to 0.0, 108.0 to 0.0, 108.0 to 108.0, 0.0 to 108.0), corners)
    }

    private class PngHeader(val width: Int, val height: Int, val bitDepth: Int, val colourType: Int)

    /** Reads the IHDR chunk; javax.imageio is not on the Android unit-test compile classpath. */
    private fun pngHeader(file: File): PngHeader = DataInputStream(file.inputStream().buffered()).use { input ->
        assertEquals("${file.name} is not a PNG", 0x89504E470D0A1A0AuL.toLong(), input.readLong())
        input.readInt() // chunk length
        assertEquals("IHDR", String(ByteArray(4).also(input::readFully), Charsets.US_ASCII))
        val width = input.readInt()
        val height = input.readInt()
        PngHeader(width, height, bitDepth = input.readUnsignedByte(), colourType = input.readUnsignedByte())
    }

    @Test
    fun `android 7 gets a png of the right size at every density`() {
        val sizes = mapOf("mdpi" to 48, "hdpi" to 72, "xhdpi" to 96, "xxhdpi" to 144, "xxxhdpi" to 192)
        for ((density, size) in sizes) {
            for (name in listOf("ic_launcher", "ic_launcher_round")) {
                val png = pngHeader(RepoFiles.res("mipmap-$density/$name.png"))
                assertEquals("$density/$name width", size, png.width)
                assertEquals("$density/$name height", size, png.height)
                // Colour type 6 = RGB with alpha: the shape needs transparent corners.
                assertEquals("$density/$name must be RGBA", 6, png.colourType)
                assertEquals(8, png.bitDepth)
            }
        }
        // An XML icon in mipmap-anydpi would win over these PNGs on Android 7; it must not come back.
        assertFalse(File(RepoFiles.root, "app/src/main/res/mipmap-anydpi").exists())
    }

    @Test
    fun `the play store graphics have the sizes play asks for`() {
        val icon = pngHeader(RepoFiles.file("docs/store-listing/graphics/icon-512.png"))
        assertEquals(512, icon.width)
        assertEquals(512, icon.height)
        // Play applies its own rounded mask, so the icon is a full square without transparency.
        assertEquals("the store icon must be opaque RGB", 2, icon.colourType)
        val feature = pngHeader(RepoFiles.file("docs/store-listing/graphics/feature-graphic-1024x500.png"))
        assertEquals(1024, feature.width)
        assertEquals(500, feature.height)
        assertEquals("the feature graphic must be opaque RGB", 2, feature.colourType)
    }
}
