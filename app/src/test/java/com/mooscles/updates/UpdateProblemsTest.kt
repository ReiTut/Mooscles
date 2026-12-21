package com.mooscles.updates

import android.system.ErrnoException
import android.system.OsConstants
import com.mooscles.ui.UpdateProblem
import com.mooscles.ui.UpdateProblem.*
import java.io.File
import java.io.IOException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Each failure the updater can name, from the place that throws it to the reason the screen explains. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class UpdateProblemsTest {
    @get:Rule val folder = TemporaryFolder()
    private val sha = "ab".repeat(32)
    private val signing = ApkSigningIdentity(setOf("original"))
    private val installed = ApkIdentity("com.mooscles", 5, "1.5", 26, signing)
    private val candidate = ApkIdentity("com.mooscles", 6, "1.6", 26, signing)
    private val metadata = UpdateMetadata("com.mooscles", 6, "1.6", 26, "Mooscles-6.apk", 3, sha)

    private fun checkProblem(response: () -> HttpResponse): UpdateProblem {
        val error = assertThrows(ReleaseCheckException::class.java) {
            ReleaseClient({ _, _ -> response() }) { 1_000L }.check("com.mooscles", 5, 35)
        }
        return UpdateProblems.from(error, network = true)
    }

    private fun verifyProblem(block: () -> Unit) =
        UpdateProblems.from(assertThrows(ApkVerificationException::class.java) { block() }, network = true)

    private fun identityProblem(metadata: UpdateMetadata = this.metadata, candidate: ApkIdentity = this.candidate, sdk: Int = 35) =
        verifyProblem { ApkVerificationPolicy.verifyIdentity(metadata, installed, candidate, sdk) }

    @Test fun checkFailuresNameTheirReason() {
        assertEquals(CONNECTION, checkProblem { throw IOException("offline") })
        assertEquals(RATE_LIMITED, checkProblem { HttpResponse(403) })
        assertEquals(RATE_LIMITED, checkProblem { HttpResponse(429) })
        assertEquals(GITHUB_UNAVAILABLE, checkProblem { HttpResponse(503) })
        assertEquals(GITHUB_UNAVAILABLE, checkProblem { HttpResponse(304) })
        assertEquals(RELEASES_UNAVAILABLE, checkProblem { HttpResponse(404) })
        assertEquals(INVALID_RELEASE_DATA, checkProblem { HttpResponse(418) })
        assertEquals(INVALID_RELEASE_DATA, checkProblem { HttpResponse(200, body = "not a list") })
        assertEquals(INVALID_RELEASE_DATA, checkProblem { HttpResponse(200, body = "x".repeat(2 * 1024 * 1024 + 1)) })
    }

    @Test fun verificationFailuresNameTheirReason() {
        val apk = File(folder.root, "update.apk").apply { writeText("abc") }
        assertEquals(DOWNLOAD_INCOMPLETE, verifyProblem { ApkVerificationPolicy.verifyContents(apk, 4, sha) })
        assertEquals(INVALID_RELEASE_DATA, verifyProblem { ApkVerificationPolicy.verifyContents(apk, 3, "short") })
        assertEquals(CHECKSUM_MISMATCH, verifyProblem { ApkVerificationPolicy.verifyContents(apk, 3, sha) })
        assertEquals(INVALID_RELEASE_DATA, identityProblem(metadata.copy(applicationId = "com.other")))
        assertEquals(NOT_NEWER, identityProblem(metadata.copy(versionCode = 5)))
        assertEquals(INVALID_RELEASE_DATA, identityProblem(candidate = candidate.copy(versionCode = 7)))
        assertEquals(INVALID_RELEASE_DATA, identityProblem(candidate = candidate.copy(versionName = "1.7")))
        assertEquals(INVALID_RELEASE_DATA, identityProblem(candidate = candidate.copy(minSdk = 27)))
        assertEquals(NEEDS_NEWER_ANDROID, identityProblem(sdk = 25))
        assertEquals(SIGNING_MISMATCH, identityProblem(candidate = candidate.copy(signing = ApkSigningIdentity(setOf("other")))))
    }

    @Test fun anUnlabelledIoFailureIsTheConnectionOnlyOnTheNetwork() {
        assertEquals(CONNECTION, UpdateProblems.from(IOException("x"), network = true))
        assertEquals(UNKNOWN, UpdateProblems.from(IOException("x"), network = false))
        assertEquals(UNKNOWN, UpdateProblems.from(IllegalStateException("x"), network = true))
        assertEquals(NOT_ENOUGH_STORAGE,
            UpdateProblems.from(ApkDownloadException(NOT_ENOUGH_STORAGE, "Cannot save the verified update."), network = true))
    }

    /** A write that fails because the phone is full must not ask the user to check the connection. */
    @Test fun aFullDiskIsStorageAndNotTheConnection() {
        val full = IOException("write failed", ErrnoException("write", OsConstants.ENOSPC))
        assertEquals(NOT_ENOUGH_STORAGE, UpdateProblems.from(full, network = true))
        assertEquals(NOT_ENOUGH_STORAGE, UpdateProblems.from(IOException("copy failed", full), network = false))
        val reset = IOException("read failed", ErrnoException("read", OsConstants.ECONNRESET))
        assertEquals(CONNECTION, UpdateProblems.from(reset, network = true))
    }

    /** `UpdateManager.download` retries every IOException: a size no retry can fix must stay outside that type. */
    @Test fun anUnsupportedApkSizeIsNotRetriedAsAConnectionProblem() {
        val update = AvailableUpdate(metadata.copy(apkSize = 512L * 1024 * 1024 + 1),
            "https://github.com/ReiTut/Mooscles/releases/download/v1.6/Mooscles-6.apk",
            "https://github.com/ReiTut/Mooscles/releases/tag/v1.6", "", false)
        for (bad in listOf(update, update.copy(metadata = metadata, apkUrl = "https://example.com/Mooscles-6.apk"))) {
            val error = assertThrows(ApkVerificationException::class.java) {
                runBlocking { ApkDownload().download(bad, File(folder.root, "update.part")) {} }
            }
            assertFalse((error as Throwable) is IOException)
            assertEquals(INVALID_RELEASE_DATA, UpdateProblems.from(error, network = true))
        }
    }
}
