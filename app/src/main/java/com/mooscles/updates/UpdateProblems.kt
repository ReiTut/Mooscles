package com.mooscles.updates

import android.system.ErrnoException
import android.system.OsConstants
import com.mooscles.ui.UpdateProblem
import java.io.IOException

/** Reads the [UpdateProblem] of an updater failure; the raw text is for the log only. */
object UpdateProblems {
    /** [network]: a check or a download failed, where an [IOException] without a reason means the connection. */
    fun from(error: Throwable, network: Boolean): UpdateProblem = when {
        error is ReleaseCheckException -> error.problem
        error is ApkDownloadException -> error.problem
        error is ApkVerificationException -> error.problem
        // A full disk also reaches us as a plain IOException, with the system's error as its cause.
        generateSequence(error) { it.cause }.take(10).any { it is ErrnoException && it.errno == OsConstants.ENOSPC } ->
            UpdateProblem.NOT_ENOUGH_STORAGE
        network && error is IOException -> UpdateProblem.CONNECTION
        else -> UpdateProblem.UNKNOWN
    }
}
