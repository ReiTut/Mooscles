package com.mooscles.updates

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mooscles.MoosclesApplication
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

// The last constructor parameters are test seams: WorkManager and Android build these classes by their
// (Context, WorkerParameters) and no-argument constructors, which keep the defaults. Never rename the classes:
// WorkManager stores worker class names across updates.

class UpdateCheckWorker @JvmOverloads constructor(
    context: Context, parameters: WorkerParameters,
    private val check: suspend (app: Context, manual: Boolean) -> Boolean =
        { app, manual -> (app as MoosclesApplication).updates.check(manual) },
) : CoroutineWorker(context, parameters) {
    override suspend fun doWork(): Result = try {
        val retry = check(applicationContext, inputData.getBoolean("manual", false))
        if (retry && runAttemptCount < 6) Result.retry() else Result.success()
    } catch (e: Exception) { if (e is CancellationException) throw e; Result.retry() }
}

class UpdateDownloadWorker @JvmOverloads constructor(
    context: Context, parameters: WorkerParameters,
    private val download: suspend (app: Context, runAttempt: Int, generation: Long) -> Boolean =
        { app, runAttempt, generation -> (app as MoosclesApplication).updates.download(runAttempt, generation) },
) : CoroutineWorker(context, parameters) {
    override suspend fun doWork(): Result = try {
        if (download(applicationContext, runAttemptCount, inputData.getLong("generation", -1))) Result.retry() else Result.success()
    } catch (e: Exception) { if (e is CancellationException) throw e; Result.failure() }
}

class UpdateReplacedReceiver(
    private val foreground: suspend (MoosclesApplication) -> Unit = { it.updates.onForeground() },
) : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        val pending = goAsync()
        val app = context.applicationContext as MoosclesApplication
        app.appScope.launch { try { foreground(app) } finally { pending.finish() } }
    }
}
