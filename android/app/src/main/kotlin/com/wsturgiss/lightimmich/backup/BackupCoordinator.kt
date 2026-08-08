package com.wsturgiss.lightimmich.backup

import android.content.Context
import android.net.Uri
import android.util.Log
import com.wsturgiss.lightimmich.BuildConfig
import com.wsturgiss.lightimmich.database.BackupDatabase
import com.wsturgiss.lightimmich.database.BackupRecord
import com.wsturgiss.lightimmich.database.BackupStatus
import com.wsturgiss.lightimmich.database.BackupSummary
import com.wsturgiss.lightimmich.immich.ImmichApi
import com.wsturgiss.lightimmich.immich.ImmichAuthorizationException
import com.wsturgiss.lightimmich.immich.ImmichRepository
import com.wsturgiss.lightimmich.media.CameraMediaRepository
import com.wsturgiss.lightimmich.media.PhotoFingerprint
import com.wsturgiss.lightimmich.media.SettlingPolicy
import com.wsturgiss.lightimmich.settings.SettingsRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext

data class BackupResult(
    val discovered: Int,
    val uploaded: Int,
    val failed: Int,
    val retryNeeded: Boolean = false,
    val authorizationExpired: Boolean = false,
)

class BackupCoordinator(
    private val context: Context,
    private val db: BackupDatabase,
    private val media: CameraMediaRepository,
    private val immich: ImmichRepository,
    private val uploader: ImmichApi,
    private val settings: SettingsRepository,
) {
    companion object {
        private val mutex = Mutex()
        const val SETTLE_MS = 30_000L
    }

    suspend fun discover(): Int = mutex.withLock {
        withContext(Dispatchers.IO) {
            val now = System.currentTimeMillis()
            val scan = media.scan()
            val records = scan.photos.map { it.toBackupRecord(now) }
            val inserted = db.records().insert(records).count { it > 0 }
            val repaired = scan.photos.sumOf { db.records().repairSize(it.volume, it.id, it.size, now) }
            if (scan.photos.isNotEmpty()) db.records().markMissing(scan.photos.map { it.uri.toString() }, now)
            db.summary().save(
                (db.summary().get() ?: BackupSummary()).copy(
                    lastScanMillis = now,
                    discovered = inserted,
                    waiting = db.records().pendingCount(),
                    operation = "Idle",
                    pathCategories = "Pictures/Light, Pictures/Screenshots",
                ),
            )
            if (BuildConfig.DEBUG) Log.i("PhotoBackupMedia", "database already=${records.size - inserted} inserted=$inserted repairedSizes=$repaired")
            inserted
        }
    }

    suspend fun run(): BackupResult = mutex.withLock {
        withContext(Dispatchers.IO) {
            val startedAt = System.currentTimeMillis()
            db.summary().save(
                (db.summary().get() ?: BackupSummary()).copy(
                    lastAttemptMillis = startedAt,
                    operation = "Scanning",
                ),
            )
            val recovered = db.records().recoverInterrupted(startedAt)
            if (BuildConfig.DEBUG && recovered > 0) Log.i("PhotoBackupWorker", "recovered interrupted=$recovered")

            val scan = media.scan()
            val records = scan.photos.map { it.toBackupRecord(startedAt) }
            val inserted = db.records().insert(records).count { it > 0 }
            val repaired = scan.photos.sumOf { db.records().repairSize(it.volume, it.id, it.size, startedAt) }
            if (scan.photos.isNotEmpty()) db.records().markMissing(scan.photos.map { it.uri.toString() }, startedAt)

            if (BuildConfig.DEBUG) {
                Log.i("PhotoBackupMedia", "database already=${records.size - inserted} inserted=$inserted repairedSizes=$repaired pending=${db.records().pendingCount()}")
            }
            db.summary().save(
                (db.summary().get() ?: BackupSummary()).copy(
                    lastScanMillis = startedAt,
                    lastAttemptMillis = startedAt,
                    discovered = inserted,
                    operation = "Syncing",
                    pathCategories = scan.photos.mapNotNull { it.relativePath?.substringBefore('/') }.distinct().joinToString(),
                ),
            )

            var uploaded = 0
            var failed = 0
            var retryNeeded = false
            var authorizationExpired = false
            var lastError: String? = null

            while (currentCoroutineContext().isActive) {
                val item = db.records().next(System.currentTimeMillis()) ?: break
                if (!isStable(item)) {
                    db.records().updateState(
                        item.id,
                        BackupStatus.PENDING,
                        retryAt = nextStableTime(item),
                        now = System.currentTimeMillis(),
                    )
                    continue
                }

                try {
                    val fingerprint = PhotoFingerprint.calculate(context.contentResolver, Uri.parse(item.contentUri), item.sizeBytes, item.mimeType)
                    if (db.records().uploadedFingerprint(fingerprint)) {
                        db.records().updateState(item.id, BackupStatus.UPLOADED, fingerprint = fingerprint, uploadedAt = System.currentTimeMillis(), now = System.currentTimeMillis())
                        continue
                    }

                    db.records().updateState(item.id, BackupStatus.UPLOADING_BYTES, fingerprint = fingerprint, attemptDelta = 1, attemptAt = System.currentTimeMillis(), now = System.currentTimeMillis())
                    val assetId = uploader.upload(immich.backupCredentials(), item)
                    db.records().updateState(item.id, BackupStatus.UPLOADED, fingerprint = fingerprint, assetId = assetId, uploadedAt = System.currentTimeMillis(), now = System.currentTimeMillis())
                    uploaded++
                } catch (error: ImmichAuthorizationException) {
                    lastError = error.message
                    db.records().updateState(item.id, BackupStatus.RETRYABLE_FAILURE, errorCode = "authorization_expired", errorMessage = lastError, now = System.currentTimeMillis())
                    failed++
                    authorizationExpired = true
                    break
                } catch (error: java.io.FileNotFoundException) {
                    lastError = "Local photo is no longer available"
                    db.records().updateState(item.id, BackupStatus.MISSING_LOCAL_FILE, errorCode = "local_missing", errorMessage = lastError, now = System.currentTimeMillis())
                    failed++
                } catch (error: UploadException) {
                    lastError = error.message
                    val delay = error.retryAfterMillis ?: ((1L shl item.attemptCount.coerceAtMost(8)) * 30_000L).coerceAtMost(6 * 60 * 60_000L)
                    db.records().updateState(
                        item.id,
                        if (error.retryable) BackupStatus.RETRYABLE_FAILURE else BackupStatus.PERMANENT_FAILURE,
                        attemptDelta = 1,
                        attemptAt = System.currentTimeMillis(),
                        retryAt = if (error.retryable) System.currentTimeMillis() + delay else null,
                        errorCode = error.code,
                        errorMessage = error.message.take(160),
                        now = System.currentTimeMillis(),
                    )
                    failed++
                    retryNeeded = error.retryable
                    if (error.retryable) break
                } catch (error: Exception) {
                    lastError = "Temporary backup error"
                    if (BuildConfig.DEBUG) Log.w("PhotoBackupWorker", "item failed category=temporary type=${error.javaClass.simpleName}")
                    db.records().updateState(item.id, BackupStatus.RETRYABLE_FAILURE, attemptDelta = 1, attemptAt = System.currentTimeMillis(), retryAt = System.currentTimeMillis() + 60_000, errorCode = "temporary", errorMessage = lastError, now = System.currentTimeMillis())
                    failed++
                    retryNeeded = true
                    break
                }
            }

            val endedAt = System.currentTimeMillis()
            if (uploaded > 0) settings.success(endedAt)
            val summary = db.summary().get() ?: BackupSummary()
            db.summary().save(
                summary.copy(
                    lastScanMillis = startedAt,
                    lastAttemptMillis = endedAt,
                    lastSuccessMillis = if (uploaded > 0) endedAt else summary.lastSuccessMillis,
                    discovered = inserted,
                    uploaded = uploaded,
                    failed = failed,
                    operation = "Idle",
                    lastError = if (authorizationExpired) lastError else lastError ?: db.records().nextDelayedRetryError(endedAt) ?: if (failed > 0) "Backup needs attention" else null,
                ),
            )
            BackupResult(inserted, uploaded, failed, retryNeeded, authorizationExpired)
        }
    }

    private fun isStable(item: BackupRecord) = SettlingPolicy.isStable(
        System.currentTimeMillis(), item.dateTakenMillis, item.dateAddedSeconds, item.dateModifiedSeconds, SETTLE_MS,
    )

    private fun nextStableTime(item: BackupRecord): Long {
        val reference = maxOf(
            SettlingPolicy.referenceTimeMillis(item.dateTakenMillis, item.dateAddedSeconds) ?: 0,
            item.dateModifiedSeconds?.times(1000) ?: 0,
        )
        return System.currentTimeMillis() + (SETTLE_MS - (System.currentTimeMillis() - reference)).coerceAtLeast(1_000)
    }

    private fun com.wsturgiss.lightimmich.media.LocalPhoto.toBackupRecord(now: Long) = BackupRecord(
        mediaStoreId = id,
        mediaStoreVolume = volume,
        contentUri = uri.toString(),
        displayName = name,
        relativePath = relativePath,
        mimeType = mimeType,
        sizeBytes = size,
        dateTakenMillis = dateTaken,
        dateAddedSeconds = dateAdded,
        dateModifiedSeconds = dateModified,
        width = width,
        height = height,
        createdAtMillis = now,
        updatedAtMillis = now,
    )
}
