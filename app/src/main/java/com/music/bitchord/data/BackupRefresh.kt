package com.music.bitchord.data

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import com.music.bitchord.data.stats.StatsBackup
import java.util.concurrent.TimeUnit

/**
 * Rewrites the liked songs and listening stats files every 15 minutes, on top of
 * the writes made when either changes — so a file that was deleted, or a write
 * that failed, is put right without waiting for the next like or song. Runs
 * through WorkManager, so it carries on with the app closed; Android may hold a
 * run back while the device is dozing.
 */
object BackupRefresh {
    private const val WORK_NAME = "hertz_backup_refresh"

    fun schedule(context: Context) {
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.KEEP,
            PeriodicWorkRequestBuilder<BackupRefreshWorker>(15, TimeUnit.MINUTES).build(),
        )
    }
}

class BackupRefreshWorker(context: Context, params: WorkerParameters) : CoroutineWorker(context, params) {
    override suspend fun doWork(): Result {
        // The application has opened both stores by the time a worker runs. Each
        // write is on its own, so one failing doesn't stop the other.
        runCatching { LikedBackup.refresh() }
        runCatching { StatsBackup.saveNow() }
        return Result.success()
    }
}
