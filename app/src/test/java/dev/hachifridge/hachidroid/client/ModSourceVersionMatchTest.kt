package dev.hachifridge.hachidroid.client

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ModSourceVersionMatchTest {

    @Test
    fun exactAndPrefixVariantsMatch() {
        assertTrue(ModSource.versionsMatch("v0.33.1", "v0.33.1"))
        assertTrue(ModSource.versionsMatch("v0.33.1", "0.33.1"))
        assertTrue(ModSource.versionsMatch("0.33.1", "v0.33.1"))
        assertTrue(ModSource.versionsMatch("v0.33.1", "v0.33.1-37079ed"))
    }

    @Test
    fun dirtyOrDifferentVersionsDoNotMatch() {
        assertFalse(ModSource.versionsMatch("v0.33.1", ""))
        assertFalse(ModSource.versionsMatch("", "v0.33.1"))
        assertFalse(ModSource.versionsMatch("v0.33.1", "v0.33.0"))
        assertFalse(ModSource.versionsMatch("v0.33.1", "v0.33.1-37079ed-dirty"))
        assertFalse(ModSource.versionsMatch("v0.33.1", "v0.33.10"))
    }
}
