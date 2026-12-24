package com.alquranicruqyahhealing.poralekha.infra

import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogCodec
import com.alquranicruqyahhealing.poralekha.core.catalog.CatalogParser
import com.alquranicruqyahhealing.poralekha.core.catalog.SiteUrls
import com.alquranicruqyahhealing.poralekha.core.model.Catalog
import java.io.File
import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.buildJsonArray
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonArray
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assume.assumeTrue
import org.junit.Test

/**
 * How `assets/catalog.json` is produced: the saved site home page
 * (`app/src/test/resources/fixtures/site-index.html`) goes through the app's own [CatalogParser].
 *
 * To re-bundle the catalog for a release, replace the fixture with a fresh copy of the home page
 * and run
 *
 *     PORALEKHA_UPDATE_CATALOG=1 ./gradlew cleanTestDebugUnitTest testDebugUnitTest --tests '*BundledCatalogUpdateTest*'
 *
 * Without that variable the rewriting test is skipped and nothing in the source tree is touched.
 */
class BundledCatalogUpdateTest {
    private val fixture = RepoFiles.file("app/src/test/resources/fixtures/site-index.html")
    private val asset = File(RepoFiles.root, "app/src/main/assets/catalog.json")

    private fun parsedHomePage(): Catalog = CatalogParser().parse(fixture.readText(Charsets.UTF_8), SiteUrls.SITE_URL)

    @Test
    fun `the json written for the asset decodes back to the parsed home page`() {
        val parsed = parsedHomePage()
        val decoded = CatalogCodec.decode(assetJson(parsed))
        assertEquals(parsed.source, decoded.source)
        assertEquals(parsed.sections, decoded.sections)
        assertEquals("the asset must not look like a refreshed copy", 0L, decoded.savedAt)
    }

    @Test
    fun `rewrites the bundled catalog from the home page fixture when asked`() {
        assumeTrue("set PORALEKHA_UPDATE_CATALOG=1 to rewrite the asset", System.getenv(UPDATE_FLAG) == "1")
        val parsed = parsedHomePage()
        assertTrue("the fixture has no catalog in it", parsed.pageCount > 0)
        asset.writeText(assetJson(parsed), Charsets.UTF_8)
        println("wrote ${asset.path}: ${parsed.sections.size} sections, ${parsed.pageCount} pages")
    }

    private companion object {
        const val UPDATE_FLAG = "PORALEKHA_UPDATE_CATALOG"

        @OptIn(ExperimentalSerializationApi::class)
        val pretty = Json {
            prettyPrint = true
            prettyPrintIndent = " "
        }

        /** The asset's layout: no `savedAt`, every field written out, one-space indent. */
        fun assetJson(catalog: Catalog): String {
            val root: JsonObject = buildJsonObject {
                put("source", catalog.source)
                putJsonArray("sections") {
                    for (section in catalog.sections) {
                        add(
                            buildJsonObject {
                                put("emoji", section.emoji)
                                put("title", section.title)
                                put("note", section.note)
                                put(
                                    "pages",
                                    buildJsonArray {
                                        for (page in section.pages) {
                                            add(
                                                buildJsonObject {
                                                    put("href", page.href)
                                                    put("kind", page.kind)
                                                    put("name", page.name)
                                                    put("desc", page.desc)
                                                    put("size", page.sizeLabel)
                                                },
                                            )
                                        }
                                    },
                                )
                            },
                        )
                    }
                }
            }
            return pretty.encodeToString(JsonObject.serializer(), root)
        }
    }
}
