package com.mooscles.backup

object BackupTexts {
    /** True when importing would change nothing, so the dialog offers only OK. The planner decides. */
    fun isNothingNew(summary: ImportSummary) = summary.nothingToAdd
}
