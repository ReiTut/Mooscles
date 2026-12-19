package com.mooscles.updates

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.work.ListenableWorker
import androidx.work.ListenableWorker.Result
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import androidx.work.testing.TestListenableWorkerBuilder
import androidx.work.workDataOf
import com.mooscles.MoosclesApplication
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import java.io.IOException

/** The results WorkManager acts on; how the work is queued is in [UpdateSchedulingHostTest]. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class UpdateWorkersHostTest {
    private val context: Context = ApplicationProvider.getApplicationContext()

    private fun checkWorker(attempt: Int = 0, manual: Boolean = false, check: suspend (Boolean) -> Boolean) =
        TestListenableWorkerBuilder<UpdateCheckWorker>(context).setRunAttemptCount(attempt).setInputData(workDataOf("manual" to manual))
            .setWorkerFactory(factory { c, p -> UpdateCheckWorker(c, p) { app, m -> assertTrue(app is MoosclesApplication); check(m) } }).build()

    private fun downloadWorker(attempt: Int = 0, generation: Long? = null, download: suspend (Int, Long) -> Boolean) =
        TestListenableWorkerBuilder<UpdateDownloadWorker>(context).setRunAttemptCount(attempt)
            .setInputData(generation?.let { workDataOf("generation" to it) } ?: workDataOf())
            .setWorkerFactory(factory { c, p -> UpdateDownloadWorker(c, p) { _, a, g -> download(a, g) } }).build()

    private fun factory(create: (Context, WorkerParameters) -> ListenableWorker) = object : WorkerFactory() {
        override fun createWorker(appContext: Context, workerClassName: String, workerParameters: WorkerParameters) = create(appContext, workerParameters)
    }

    @Test fun aCheckWithNothingToRetrySucceedsAndPassesTheManualFlag() = runBlocking {
        var manual = false
        assertEquals(Result.success(), checkWorker(manual = true) { manual = it; false }.doWork())
        assertTrue(manual)
    }

    @Test fun aCheckAskingToRetryRetriesUntilTheSixthAttempt() = runBlocking {
        assertEquals(Result.retry(), checkWorker(attempt = 5) { true }.doWork())
        assertEquals(Result.success(), checkWorker(attempt = 6) { true }.doWork())
    }

    @Test fun aCheckThatThrowsIsRetriedButCancellationIsNotSwallowed() = runBlocking {
        assertEquals(Result.retry(), checkWorker(attempt = 9) { throw IOException("offline") }.doWork())
        assertThrows(CancellationException::class.java) { runBlocking { checkWorker { throw CancellationException("stopped") }.doWork() } }
        Unit
    }

    @Test fun aFinishedDownloadSucceedsAndReceivesItsAttemptAndGeneration() = runBlocking {
        var seen: Pair<Int, Long>? = null
        assertEquals(Result.success(), downloadWorker(attempt = 3, generation = 42) { a, g -> seen = a to g; false }.doWork())
        assertEquals(3 to 42L, seen)
        downloadWorker { a, g -> seen = a to g; false }.doWork()
        assertEquals(0 to -1L, seen)
    }

    @Test fun aDownloadAskingToRetryRetries() = runBlocking {
        assertEquals(Result.retry(), downloadWorker(attempt = 2, generation = 1) { _, _ -> true }.doWork())
    }

    @Test fun aDownloadThatThrowsFailsButCancellationIsNotSwallowed() = runBlocking {
        assertEquals(Result.failure(), downloadWorker(generation = 1) { _, _ -> throw IOException("disk full") }.doWork())
        assertThrows(CancellationException::class.java) { runBlocking { downloadWorker { _, _ -> throw CancellationException("stopped") }.doWork() } }
        Unit
    }

    @Test fun onlyMyPackageReplacedRunsTheForegroundReconcile() {
        var runs = 0
        val receiver = UpdateReplacedReceiver { runs++ }
        for (action in listOf(Intent.ACTION_PACKAGE_REPLACED, Intent.ACTION_BOOT_COMPLETED, null)) receiver.onReceive(context, Intent(action))
        assertEquals(0, runs)
        assertFalse(shadowOf(receiver).wentAsync())
        val finished = receiver.pendingResult()
        receiver.onReceive(context, Intent(Intent.ACTION_MY_PACKAGE_REPLACED))
        shadowOf(android.os.Looper.getMainLooper()).idle()
        finished()
        assertEquals(1, runs)
    }
}
