package com.mooscles.backup

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BackupTextsTest {
    @Test fun nothingNewFollowsThePlanner() {
        // Zero counts alone do not mean nothing new: a new folder or catalog exercise is still added.
        assertFalse(BackupTexts.isNothingNew(ImportSummary(0, 3, 0, 1, 0, restoresPreferences = false, nothingToAdd = false)))
        assertTrue(BackupTexts.isNothingNew(ImportSummary(0, 3, 0, 1, 0, restoresPreferences = false, nothingToAdd = true)))
    }
}
