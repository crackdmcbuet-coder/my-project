package com.alquranicruqyahhealing.poralekha.infra

import com.alquranicruqyahhealing.poralekha.BuildConfig
import javax.xml.parsers.DocumentBuilderFactory
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element

/**
 * The Play Store texts in docs/store-listing and the publishing guide are pasted into Play Console
 * and onto the site by hand. These checks keep them within Play's limits and in step with what the
 * app really declares (permissions, package name, site host).
 */
class StoreListingTest {
    private val locales = listOf("bn-BD", "en-US")
    private val policies = listOf("privacy-policy-bn.md", "privacy-policy-en.md")

    private fun listing(locale: String, name: String): String =
        RepoFiles.text("docs/store-listing/$locale/$name.txt").trim()

    /** Play counts characters, not bytes; Bengali marks count one each. */
    private fun String.characters(): Int = codePointCount(0, length)

    private val manifest: Element by lazy {
        DocumentBuilderFactory.newInstance().apply { isNamespaceAware = true }.newDocumentBuilder()
            .parse(RepoFiles.file("app/src/main/AndroidManifest.xml")).documentElement
    }

    private fun Element.androidName(): String = getAttributeNS("http://schemas.android.com/apk/res/android", "name")

    private fun elements(tag: String): List<Element> {
        val nodes = manifest.getElementsByTagName(tag)
        return (0 until nodes.length).map { nodes.item(it) as Element }
    }

    @Test
    fun `titles and descriptions fit the play console limits`() {
        for (locale in locales) {
            val title = listing(locale, "title")
            val short = listing(locale, "short-description")
            val full = listing(locale, "full-description")
            assertTrue("$locale title is blank", title.isNotBlank())
            assertTrue("$locale title has ${title.characters()} characters (limit 30)", title.characters() <= 30)
            assertFalse("$locale title must be one line", '\n' in title)
            assertTrue("$locale short description is blank", short.isNotBlank())
            assertTrue("$locale short description has ${short.characters()} characters (limit 80)", short.characters() <= 80)
            assertFalse("$locale short description must be one line", '\n' in short)
            assertTrue("$locale full description is too short to be useful", full.characters() >= 500)
            assertTrue("$locale full description has ${full.characters()} characters (limit 4000)", full.characters() <= 4000)
        }
    }

    @Test
    fun `the bengali title starts with the app name`() {
        val appName = Regex("""<string name="app_name">(.*?)</string>""")
            .find(RepoFiles.text("app/src/main/res/values/strings.xml"))!!.groupValues[1]
        assertTrue(listing("bn-BD", "title").startsWith(appName))
        assertTrue(listing("en-US", "title").startsWith("Poralekha"))
    }

    @Test
    fun `descriptions are honest about sync and keep the author credit`() {
        val bn = listing("bn-BD", "full-description")
        val en = listing("en-US", "full-description")
        // Cloud sync is not in the app; the listing has to say so rather than leave it to be assumed.
        assertTrue("সিঙ্ক" in bn && "নেই" in bn)
        assertTrue("not available in this version" in en)
        for (text in listOf(bn, en)) {
            assertTrue("ফয়সাল আহমেদ সাবিত" in text)
            assertTrue("Faisal Ahmed Sabit" in text)
            assertTrue(BuildConfig.SITE_URL.removePrefix("https://").trimEnd('/') in text)
        }
    }

    @Test
    fun `both privacy policies explain every permission in the manifest`() {
        val permissions = elements("uses-permission").map { it.androidName().substringAfterLast('.') }
        assertTrue("the manifest should at least ask for INTERNET", "INTERNET" in permissions)
        for (policy in policies) {
            val text = RepoFiles.text("docs/store-listing/$policy")
            for (permission in permissions) {
                assertTrue("$policy does not mention $permission", "`$permission`" in text)
            }
            // And it must not explain permissions the app does not have.
            val explained = Regex("""\| `([A-Z_]+)` \|""").findAll(text).map { it.groupValues[1] }.toList()
            assertEquals("$policy permission table", permissions.sorted(), explained.sorted())
        }
    }

    @Test
    fun `both privacy policies name the package, the site and the missing cloud sync`() {
        for (policy in policies) {
            val text = RepoFiles.text("docs/store-listing/$policy")
            assertTrue("$policy: package name", BuildConfig.APPLICATION_ID in text)
            assertTrue("$policy: site address", BuildConfig.SITE_URL in text)
        }
        assertTrue("ক্লাউড সিঙ্ক" in RepoFiles.text("docs/store-listing/privacy-policy-bn.md"))
        assertTrue("cloud sync" in RepoFiles.text("docs/store-listing/privacy-policy-en.md"))
    }

    @Test
    fun `the asset links template in the publishing guide matches the app`() {
        val guide = RepoFiles.text("docs/PUBLISHING.md")
        val block = Regex("""```json\n(.*?)```""", RegexOption.DOT_MATCHES_ALL).findAll(guide)
            .map { it.groupValues[1] }.single { "sha256_cert_fingerprints" in it }
        val statement = Json.parseToJsonElement(block).jsonArray.single().jsonObject
        assertEquals(
            listOf("delegate_permission/common.handle_all_urls"),
            statement.getValue("relation").jsonArray.map { it.jsonPrimitive.content },
        )
        val target = statement.getValue("target").jsonObject
        assertEquals("android_app", target.getValue("namespace").jsonPrimitive.content)
        assertEquals(BuildConfig.APPLICATION_ID, target.getValue("package_name").jsonPrimitive.content)
        assertTrue(target.getValue("sha256_cert_fingerprints").jsonArray.isNotEmpty())

        // The file must be hosted on the host the manifest's https intent filter claims.
        val hosts = elements("data").map { it.getAttributeNS("http://schemas.android.com/apk/res/android", "host") }.filter { it.isNotEmpty() }
        assertEquals(listOf(BuildConfig.SITE_URL.removePrefix("https://").trimEnd('/')), hosts)
        assertTrue("https://${hosts.single()}/.well-known/assetlinks.json" in guide)
    }

    @Test
    fun `the signing snippet in the publishing guide keeps secrets out of the repository`() {
        val guide = RepoFiles.text("docs/PUBLISHING.md")
        val ignored = RepoFiles.text(".gitignore").lines().map { it.trim() }
        for (pattern in listOf("keystore.properties", "*.jks", "*.keystore")) {
            assertTrue("$pattern must be git-ignored", pattern in ignored)
        }
        // The properties and the environment variables the snippet reads are the ones the guide documents.
        for (key in listOf("storeFile", "storePassword", "keyAlias", "keyPassword")) {
            assertTrue("signingValue(\"$key\"" in guide)
            assertTrue("\n$key=" in guide)
        }
        for (env in listOf("PORALEKHA_KEYSTORE_FILE", "PORALEKHA_KEYSTORE_PASSWORD", "PORALEKHA_KEY_ALIAS", "PORALEKHA_KEY_PASSWORD")) {
            assertTrue(env, Regex("""signingValue\("\w+", "$env"\)""").containsMatchIn(guide))
        }
        assertTrue("import java.util.Properties" in guide)
    }
}
