package com.wsturgiss.lightimmich
import android.app.Application
import com.wsturgiss.lightimmich.backup.BackupCoordinator
import com.wsturgiss.lightimmich.backup.BackupScheduler
import com.wsturgiss.lightimmich.database.BackupDatabase
import com.wsturgiss.lightimmich.immich.ImmichApi
import com.wsturgiss.lightimmich.immich.ImmichRepository
import com.wsturgiss.lightimmich.immich.SecureCredentialStore
import com.wsturgiss.lightimmich.media.CameraMediaRepository
import com.wsturgiss.lightimmich.settings.SettingsRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
class AppContainer(app: Application) {
    val database = BackupDatabase.create(app)
    val settings = SettingsRepository(app)

    private val http = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(2, TimeUnit.MINUTES)
        .callTimeout(3, TimeUnit.MINUTES)
        .build()
    private val credentials = SecureCredentialStore(app)
    private val immichApi = ImmichApi(app.contentResolver, http)

    val immich = ImmichRepository(immichApi, credentials)
    val coordinator = BackupCoordinator(
        context = app,
        db = database,
        media = CameraMediaRepository(app),
        immich = immich,
        uploader = immichApi,
        settings = settings,
    )
}

class PhotoBackupApplication : Application() {
    lateinit var container: AppContainer
        private set

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
        BackupScheduler.cancelLegacyManual(this)
        appScope.launch {
            val prefs = container.settings.flow.first()
            // Existing configured accounts predate automatic backup being armed at setup.
            if (container.immich.connected()) container.settings.armAutomatic()
            BackupScheduler.periodic(this@PhotoBackupApplication, prefs.cellular, prefs.periodic, prefs.periodicMinutes)
            if (prefs.periodic && (prefs.nextSyncMillis == null || prefs.nextSyncMillis <= System.currentTimeMillis())) {
                container.settings.nextSync(BackupScheduler.nextPeriodicSyncMillis(prefs.periodicMinutes))
            }
        }
    }
}
