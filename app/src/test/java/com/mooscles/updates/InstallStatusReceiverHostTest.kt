package com.mooscles.updates

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInstaller
import android.content.pm.ResolveInfo
import android.net.Uri
import android.os.Bundle
import androidx.test.core.app.ApplicationProvider
import com.mooscles.MoosclesApplication
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadow.api.Shadow
import org.robolectric.shadows.ShadowBroadcastPendingResult
import org.robolectric.shadows.ShadowLog
import org.robolectric.util.ReflectionHelpers
import org.robolectric.util.ReflectionHelpers.ClassParameter
import java.io.IOException
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.TimeUnit

/** Gives a receiver called directly the pending result Android sets on a real broadcast; waits for its finish(). */
internal fun BroadcastReceiver.pendingResult(): () -> Unit {
    val result = ReflectionHelpers.callStaticMethod<BroadcastReceiver.PendingResult>(ShadowBroadcastPendingResult::class.java, "create",
        ClassParameter.from(Int::class.javaPrimitiveType, 0), ClassParameter.from(String::class.java, null),
        ClassParameter.from(Bundle::class.java, null), ClassParameter.from(Boolean::class.javaPrimitiveType, false))
    ReflectionHelpers.callInstanceMethod<Unit>(this, "setPendingResult", ClassParameter.from(BroadcastReceiver.PendingResult::class.java, result))
    return { Shadow.extract<ShadowBroadcastPendingResult>(result).future.get(5, TimeUnit.SECONDS) }
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class InstallStatusReceiverHostTest {
    private data class Recorded(val sessionId: Int, val status: Int, val message: String?, val approvalUri: String?)
    private lateinit var context: Context
    private val recorded = CopyOnWriteArrayList<Recorded>()
    private val receiver = InstallStatusReceiver { app, sessionId, status, message, approvalUri ->
        assertTrue(app is MoosclesApplication)
        recorded += Recorded(sessionId, status, message, approvalUri)
    }

    @Before fun setup() { context = ApplicationProvider.getApplicationContext() }

    @Test fun resultsForAnotherActionAreIgnored() {
        receiver.onReceive(context, result(5).setAction("com.mooscles.updates.OTHER"))
        assertIgnored()
    }

    @Test fun resultsNotRoutedToAnInstallSessionAreIgnored() {
        for (data in listOf(null, "https://install/5", "mooscles-update://other/5", "mooscles-update://install/five")) {
            receiver.onReceive(context, Intent(UpdateInstaller.ACTION_INSTALL_RESULT).apply { this.data = data?.let(Uri::parse) })
        }
        assertIgnored()
    }

    @Test fun aSessionExtraThatDisagreesWithTheRouteIsIgnored() {
        receiver.onReceive(context, result(5).putExtra(PackageInstaller.EXTRA_SESSION_ID, 6))
        assertIgnored()
    }

    @Test fun everyInstallStatusIsRecordedForItsSessionWithTheMessageCappedAt500Characters() {
        val statuses = listOf(PackageInstaller.STATUS_SUCCESS, PackageInstaller.STATUS_PENDING_USER_ACTION,
            PackageInstaller.STATUS_FAILURE, PackageInstaller.STATUS_FAILURE_ABORTED, PackageInstaller.STATUS_FAILURE_BLOCKED,
            PackageInstaller.STATUS_FAILURE_CONFLICT, PackageInstaller.STATUS_FAILURE_INCOMPATIBLE,
            PackageInstaller.STATUS_FAILURE_INVALID, PackageInstaller.STATUS_FAILURE_STORAGE)
        for (status in statuses) {
            val receiver = InstallStatusReceiver { _, sessionId, recordedStatus, message, approvalUri ->
                recorded += Recorded(sessionId, recordedStatus, message, approvalUri)
            }
            val finished = receiver.pendingResult()
            receiver.onReceive(context, result(5).putExtra(PackageInstaller.EXTRA_SESSION_ID, 5)
                .putExtra(PackageInstaller.EXTRA_STATUS, status).putExtra(PackageInstaller.EXTRA_STATUS_MESSAGE, "x".repeat(600)))
            finished()
        }
        assertEquals(statuses.map { Recorded(5, it, "x".repeat(500), null) }, recorded)
    }

    @Test fun missingExtrasFallBackToTheRoutedSessionAndAFailure() {
        val finished = receiver.pendingResult()
        receiver.onReceive(context, result(7))
        finished()
        assertEquals(listOf(Recorded(7, PackageInstaller.STATUS_FAILURE, null, null)), recorded)
    }

    @Test fun aSystemApprovalIsReadOnAndroid13AndLater() = assertApprovalRecorded()

    @Config(sdk = [28])
    @Test fun aSystemApprovalIsReadOnOlderAndroid() = assertApprovalRecorded()

    @Test fun anApprovalThatIsNotTheSystemInstallerIsDroppedButTheStatusIsKept() {
        val session = createSession()
        val finished = receiver.pendingResult()
        receiver.onReceive(context, pendingApproval(session, system = false))
        finished()
        assertEquals(listOf(Recorded(session, PackageInstaller.STATUS_PENDING_USER_ACTION, null, null)), recorded)
    }

    @Test fun aStorageFailureIsLoggedInsteadOfCrashingTheApp() {
        ShadowLog.clear()
        val failing = InstallStatusReceiver { _, _, _, _, _ -> throw IOException("disk full") }
        val finished = failing.pendingResult()
        failing.onReceive(context, result(5))
        finished()
        assertTrue(ShadowLog.getLogsForTag("MoosclesUpdater").any { it.msg == "Could not persist installation status" && it.throwable is IOException })
    }

    private fun assertApprovalRecorded() {
        val session = createSession()
        val finished = receiver.pendingResult()
        receiver.onReceive(context, pendingApproval(session, system = true))
        finished()
        val saved = recorded.single()
        assertEquals(session, saved.sessionId)
        assertEquals(PackageInstaller.STATUS_PENDING_USER_ACTION, saved.status)
        val approval = Intent.parseUri(saved.approvalUri, Intent.URI_INTENT_SCHEME)
        assertEquals("com.android.packageinstaller", approval.component?.packageName)
        assertEquals(session, approval.getIntExtra(PackageInstaller.EXTRA_SESSION_ID, -1))
    }

    private fun assertIgnored() {
        assertTrue(recorded.isEmpty())
        assertFalse(shadowOf(receiver).wentAsync())
    }

    private fun result(session: Int) = Intent(UpdateInstaller.ACTION_INSTALL_RESULT, Uri.parse("mooscles-update://install/$session"))

    private fun createSession(): Int = context.packageManager.packageInstaller.createSession(
        PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL))

    private fun pendingApproval(session: Int, system: Boolean): Intent {
        val approval = Intent("android.content.pm.action.CONFIRM_INSTALL").putExtra(PackageInstaller.EXTRA_SESSION_ID, session)
        shadowOf(context.packageManager).addResolveInfoForIntent(approval, ResolveInfo().apply {
            activityInfo = ActivityInfo().apply {
                name = "com.android.packageinstaller.PackageInstallerActivity"
                packageName = "com.android.packageinstaller"
                applicationInfo = ApplicationInfo().apply {
                    packageName = "com.android.packageinstaller"
                    flags = if (system) ApplicationInfo.FLAG_SYSTEM else 0
                }
            }
        })
        return result(session).putExtra(PackageInstaller.EXTRA_SESSION_ID, session)
            .putExtra(PackageInstaller.EXTRA_STATUS, PackageInstaller.STATUS_PENDING_USER_ACTION)
            .putExtra(Intent.EXTRA_INTENT, approval)
    }
}
