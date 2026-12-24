package com.alquranicruqyahhealing.poralekha.feature.reader

import android.graphics.Bitmap
import android.graphics.Color
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import java.io.Closeable
import java.io.File
import java.io.IOException
import kotlin.math.sqrt

/**
 * A PDF opened with the platform [PdfRenderer]. The renderer allows one open page at a time and
 * is not thread-safe, so every call is serialised here; call them off the main thread.
 */
class PdfDocument private constructor(
    private val descriptor: ParcelFileDescriptor,
    private val renderer: PdfRenderer,
    /** Height / width of every page. */
    val aspectRatios: List<Float>,
) : Closeable {
    val pageCount: Int get() = aspectRatios.size
    private var closed = false

    /**
     * Renders page [index] [width] px wide on white paper. Returns null when the document was
     * closed meanwhile or there is not enough memory even for a smaller bitmap. A very long page
     * is rendered narrower, see [cappedWidth].
     */
    @Synchronized
    fun render(index: Int, width: Int): Bitmap? {
        if (closed || index !in 0 until pageCount || width <= 0) return null
        var target = cappedWidth(width, aspectRatios[index])
        repeat(3) {
            val height = (target * aspectRatios[index]).toInt().coerceAtLeast(1)
            try {
                val bitmap = Bitmap.createBitmap(target, height, Bitmap.Config.ARGB_8888)
                bitmap.eraseColor(Color.WHITE)
                renderer.openPage(index).use { page ->
                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                }
                return bitmap
            } catch (_: OutOfMemoryError) {
                target /= 2
                if (target < 64) return null
            } catch (_: RuntimeException) {
                return null // a damaged page: leave it blank instead of crashing the viewer
            }
        }
        return null
    }

    @Synchronized
    override fun close() {
        if (closed) return
        closed = true
        runCatching { renderer.close() }
        runCatching { descriptor.close() }
    }

    companion object {
        /** @throws IOException when the file is not a PDF the platform can open (damaged, password…). */
        @Throws(IOException::class)
        fun open(file: File): PdfDocument {
            val descriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            val renderer = try {
                PdfRenderer(descriptor)
            } catch (e: Exception) {
                runCatching { descriptor.close() }
                throw IOException("cannot open PDF", e)
            }
            try {
                if (renderer.pageCount <= 0) throw IOException("PDF without pages")
                val ratios = List(renderer.pageCount) { index ->
                    renderer.openPage(index).use { page ->
                        if (page.width > 0 && page.height > 0) page.height.toFloat() / page.width else A4_RATIO
                    }
                }
                return PdfDocument(descriptor, renderer, ratios)
            } catch (e: Exception) {
                runCatching { renderer.close() }
                runCatching { descriptor.close() }
                throw if (e is IOException) e else IOException("cannot read PDF", e)
            }
        }

        private const val A4_RATIO = 1.4142f

        /** Android refuses to draw a bitmap above about 100 MB (it crashes); stay well below. */
        internal const val MAX_BITMAP_BYTES = 64L * 1024 * 1024

        /** [width], or as much of it as a page of [aspectRatio] (height / width) may have. */
        internal fun cappedWidth(width: Int, aspectRatio: Float): Int {
            val widest = sqrt(MAX_BITMAP_BYTES / 4.0 / aspectRatio.coerceAtLeast(0.001f))
            return minOf(width.toDouble(), widest).toInt().coerceAtLeast(1)
        }
    }
}
