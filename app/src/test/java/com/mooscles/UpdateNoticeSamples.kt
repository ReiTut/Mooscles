package com.mooscles

import com.mooscles.ui.UpdateNotice
import com.mooscles.ui.UpdateProblem

/**
 * One of every [UpdateNotice], and every reason of the ones that carry one. The notices without arguments come from
 * the class itself, so a new one reaches the tests that must cover it (saving and wording) without being listed here.
 */
object UpdateNoticeSamples {
    const val PAUSED_UNTIL = 1_798_000_000_000L

    private val classes = UpdateNotice::class.java.declaredClasses.toSet()

    val plain: List<UpdateNotice> = classes.mapNotNull { type ->
        type.declaredFields.firstOrNull { it.name == "INSTANCE" }?.get(null) as UpdateNotice?
    }

    val all: List<UpdateNotice> = plain +
        listOf(UpdateNotice.ChecksPaused(PAUSED_UNTIL), UpdateNotice.Available("1.6.3"), UpdateNotice.UpdatedTo("1.6.3")) +
        UpdateProblem.entries.flatMap {
            listOf(UpdateNotice.CheckFailed(it), UpdateNotice.DownloadFailed(it), UpdateNotice.InstallStartFailed(it),
                UpdateNotice.InstallFailed(it), UpdateNotice.UpdaterFailed(it))
        }

    init { check(all.map { it.javaClass }.toSet() == classes) { "A notice with an argument has no sample" } }
}
