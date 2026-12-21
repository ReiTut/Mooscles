package com.mooscles.updates

import android.content.pm.PackageInstaller
import com.mooscles.ui.UpdateProblem
import org.junit.Assert.*
import org.junit.Test

class InstallOutcomeTest {
    @Test fun approvalRemainsPendingUntilTheUserOpensConfirmation() {
        val outcome = InstallOutcomePolicy.fromStatus(PackageInstaller.STATUS_PENDING_USER_ACTION, "intent:approval")
        assertEquals(InstallOutcome.ApprovalRequired("intent:approval"), outcome)
        assertEquals(InstallOutcome.Failed(UpdateProblem.ANDROID_REFUSED), InstallOutcomePolicy.fromStatus(PackageInstaller.STATUS_PENDING_USER_ACTION, null))
    }

    @Test fun successAndUserCancellationAreDistinct() {
        assertEquals(InstallOutcome.Succeeded, InstallOutcomePolicy.fromStatus(PackageInstaller.STATUS_SUCCESS, null))
        assertEquals(InstallOutcome.Cancelled, InstallOutcomePolicy.fromStatus(PackageInstaller.STATUS_FAILURE_ABORTED, null))
    }

    @Test fun everyFailureStatusHasItsReason() {
        val expected = mapOf(
            PackageInstaller.STATUS_FAILURE_BLOCKED to UpdateProblem.ANDROID_REFUSED,
            PackageInstaller.STATUS_FAILURE_CONFLICT to UpdateProblem.SIGNING_MISMATCH,
            PackageInstaller.STATUS_FAILURE_INCOMPATIBLE to UpdateProblem.NEEDS_NEWER_ANDROID,
            PackageInstaller.STATUS_FAILURE_INVALID to UpdateProblem.ANDROID_REFUSED,
            PackageInstaller.STATUS_FAILURE_STORAGE to UpdateProblem.NOT_ENOUGH_STORAGE,
            PackageInstaller.STATUS_FAILURE to UpdateProblem.UNKNOWN,
        )
        for ((status, problem) in expected) {
            assertEquals("status $status", InstallOutcome.Failed(problem), InstallOutcomePolicy.fromStatus(status, null))
        }
    }
}
