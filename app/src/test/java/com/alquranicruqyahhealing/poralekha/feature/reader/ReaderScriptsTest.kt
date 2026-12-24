package com.alquranicruqyahhealing.poralekha.feature.reader

import com.alquranicruqyahhealing.poralekha.core.data.ThemeMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReaderScriptsTest {
    private val script = ReaderScripts.siteScript(PageTheme.of(ThemeMode.AUTO, dark = true))

    @Test
    fun `the theme carries the site's stored mode and the scheme on screen`() {
        assertEquals(PageTheme("auto", true), PageTheme.of(ThemeMode.AUTO, dark = true))
        assertEquals("dark", PageTheme.of(ThemeMode.AUTO, dark = true).scheme)
        assertEquals("light", PageTheme.of(ThemeMode.AUTO, dark = false).scheme)
        assertEquals(PageTheme("light", false), PageTheme.of(ThemeMode.LIGHT, dark = false))
        assertEquals(PageTheme("dark", true), PageTheme.of(ThemeMode.DARK, dark = true))
    }

    @Test
    fun `script writes the mode to the site's storage key and the scheme to the root element`() {
        assertTrue("app.mode = 'auto';" in script)
        assertTrue("app.scheme = 'dark';" in script)
        assertTrue("ls.setItem('poralekha_theme', app.mode)" in script)
        assertTrue("root.setAttribute('data-theme', app.scheme)" in script)

        val light = ReaderScripts.siteScript(PageTheme.of(ThemeMode.LIGHT, dark = false))
        assertTrue("app.mode = 'light';" in light)
        assertTrue("app.scheme = 'light';" in light)
    }

    @Test
    fun `script hides the cloud login pill with one identifiable style element`() {
        assertTrue("#ss-pill,#ss-box{display:none!important" in script)
        assertTrue("d.getElementById('poralekha-app-style')" in script)
        assertTrue("style.id = 'poralekha-app-style';" in script)
    }

    @Test
    fun `script is a self-contained guarded expression`() {
        assertTrue(script.startsWith("(function () {"))
        assertTrue(script.endsWith("})();"))
        assertFalse("unresolved Kotlin template", "\${" in script)
        // One-time parts are behind the installed flag; a second run only re-applies.
        assertTrue("if (!app.installed) {" in script)
        assertEquals(1, Regex("""proto\.setItem = function""").findAll(script).count())
        // The page's own call always reaches the real setItem with its own arguments.
        assertTrue("var result = rawSet.apply(this, arguments);" in script)
        // Balanced braces and parentheses (a cheap syntax check; the script has no braces in strings
        // other than the CSS rule, which is balanced itself).
        assertEquals(script.count { it == '{' }, script.count { it == '}' })
        assertEquals(script.count { it == '(' }, script.count { it == ')' })
    }

    @Test
    fun `exam observer reports through the bridge only, in the top frame, on a fresh submission`() {
        assertTrue("w['PoralekhaBridge']" in script)
        assertTrue("isTop = w.top === w" in script)
        assertTrue("if (previous && typeof previous.submittedAt === 'number') return;" in script)
        assertTrue("typeof EXAM !== 'undefined'" in script)
        assertTrue("type: 'exam'" in script)
        // No other way out of the page: no network, no eval.
        for (forbidden in listOf("fetch(", "XMLHttpRequest", "eval(", "import(", "document.cookie")) {
            assertFalse(forbidden, forbidden in script)
        }
    }

    @Test
    fun `string literals are escaped for script context`() {
        assertEquals("'plain'", ReaderScripts.js("plain"))
        assertEquals("""'it\'s \"quoted\" \\ back'""", ReaderScripts.js("""it's "quoted" \ back"""))
        assertEquals("""'a\nb\rc\u0009d'""", ReaderScripts.js("a\nb\rc\td"))
        assertEquals("""'\u003c/script\u003e\u0026'""", ReaderScripts.js("</script>&"))
        assertEquals("""'\u2028\u2029'""", ReaderScripts.js("\u2028\u2029"))
        assertEquals("'বাংলা'", ReaderScripts.js("বাংলা"))
    }

    @Test
    fun `scroll restore uses a clamped percentage and leaves a moved page alone`() {
        assertTrue("height * 40 / 100" in ReaderScripts.restoreScrollScript(40))
        assertTrue("height * 100 / 100" in ReaderScripts.restoreScrollScript(250))
        assertTrue("height * 0 / 100" in ReaderScripts.restoreScrollScript(-5))
        assertTrue("(window.pageYOffset || 0) < 2" in ReaderScripts.restoreScrollScript(40))
    }
}
