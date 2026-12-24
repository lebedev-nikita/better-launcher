package app.better.launcher

import android.content.pm.ApplicationInfo
import org.junit.Assert.*
import org.junit.Test

class AppListRulesTest {
    @Test fun `search ignores accents and case and supports Cyrillic`() {
        assertTrue(AppListRules.matches("cafe", "Café"))
        assertTrue(AppListRules.matches("елка", "Ёлка"))
        assertTrue(AppListRules.matches("google maps", "Google Карты", "Google Maps"))
        assertFalse(AppListRules.matches("maps camera", "Google Maps"))
    }
    @Test fun `rail shows only populated sections including hash and keeps home navigation`() {
        assertEquals(listOf("★", "A", "B", "V", "#"),
            AppListRules.railLetters(setOf("V", "#", "B", "A")))
        assertEquals(listOf("★", "B"), AppListRules.railLetters(setOf("B")))
        assertEquals(listOf("★"), AppListRules.railLetters(emptySet()))
        assertEquals(listOf("★", "#"), AppListRules.railLetters(setOf("#")))
        assertEquals(listOf("★") + ('A'..'Z').map(Char::toString),
            AppListRules.railLetters(('A'..'Z').map(Char::toString).toSet()))
    }
    @Test fun `favorites can move without duplication and stop at boundaries`() {
        assertEquals(listOf("b", "a", "c"), AppListRules.move(listOf("a", "b", "c"), "b", -1))
        assertEquals(listOf("a", "c", "b"), AppListRules.move(listOf("a", "b", "c"), "b", 1))
        assertEquals(listOf("a", "b"), AppListRules.move(listOf("a", "b"), "a", -1))
        assertEquals(listOf("a", "b"), AppListRules.move(listOf("a", "b"), "unknown", 1))
    }

    @Test fun `dragging across several favorites preserves folders and profile identities`() {
        val personal = "0:example/.Main"
        val work = "10:example/.Main"
        val items = listOf(personal, "folder:work", "unavailable-profile", work)
        assertEquals(listOf("folder:work", "unavailable-profile", work, personal),
            AppListRules.move(items, personal, 3))
        assertEquals(listOf(work, personal, "folder:work", "unavailable-profile"),
            AppListRules.move(items, work, -3))
        assertEquals(items, AppListRules.move(items, work, 0))
        assertEquals(emptyList<String>(), AppListRules.move(emptyList(), personal, 1))
    }
    @Test fun `number and symbol section follows every alphabet section`() {
        // Catalog supplies Latin sections after ICU transliteration; Android tests cover Cyrillic mapping.
        val letters = 'A'..'Z'
        for (letter in letters) {
            assertTrue("# must follow $letter as it does on the rail",
                AppListRules.sectionOrder("#") > AppListRules.sectionOrder(letter.toString()))
        }
    }
    @Test fun `non-removable system and restricted apps cannot be uninstalled`() {
        assertTrue(AppListRules.canUninstallApp(0))
        assertTrue(AppListRules.canUninstallApp(ApplicationInfo.FLAG_HAS_CODE))
        assertFalse(AppListRules.canUninstallApp(ApplicationInfo.FLAG_SYSTEM))
        assertFalse(AppListRules.canUninstallApp(ApplicationInfo.FLAG_SYSTEM or ApplicationInfo.FLAG_UPDATED_SYSTEM_APP))
        assertFalse(AppListRules.canUninstallApp(ApplicationInfo.FLAG_UPDATED_SYSTEM_APP))
        assertFalse(AppListRules.canUninstallApp(0, uninstallRestricted = true))
        assertFalse(AppListRules.canUninstallApp(ApplicationInfo.FLAG_SYSTEM, uninstallRestricted = true))
    }
}
