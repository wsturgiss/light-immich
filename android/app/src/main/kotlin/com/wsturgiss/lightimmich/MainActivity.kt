package com.wsturgiss.lightimmich

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.os.IBinder
import android.os.Parcel
import android.util.Log
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.lifecycleScope
import com.wsturgiss.lightimmich.ui.BackupScreen
import com.wsturgiss.lightimmich.ui.BackupViewModel
import com.wsturgiss.lightimmich.ui.DetailsScreen
import com.wsturgiss.lightimmich.ui.ImmichSetupScreen
import com.wsturgiss.lightimmich.ui.PhotoAccess
import com.wsturgiss.lightimmich.ui.PhotoBackupTheme
import com.wsturgiss.lightimmich.ui.SettingsScreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val permission = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { recreate() }
    private val vm: BackupViewModel by viewModels()
    private val lightOsKeys = LightOsKeyDispatcher()

    override fun onKeyUp(keyCode: Int, event: KeyEvent): Boolean {
        if (keyCode == KeyEvent.KEYCODE_CAMERA) {
            lightOsKeys.forward(keyCode, event)
            return true
        }
        return super.onKeyUp(keyCode, event)
    }

    override fun onResume() {
        super.onResume()
        if (hasFullPhotoAccess()) vm.scan()
    }

    private fun hasFullPhotoAccess() = ContextCompat.checkSelfPermission(
        this,
        if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_IMAGES else Manifest.permission.READ_EXTERNAL_STORAGE,
    ) == PackageManager.PERMISSION_GRANTED

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lightOsKeys.bind()
        setContent {
            PhotoBackupTheme {
                val state by vm.state.collectAsStateWithLifecycle()
                var details by remember { mutableStateOf(false) }
                var immichSetup by remember { mutableStateOf(false) }
                var settings by remember { mutableStateOf(false) }
                val full = hasFullPhotoAccess()
                val limited = Build.VERSION.SDK_INT >= 34 && ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED) == PackageManager.PERMISSION_GRANTED
                val access = if (full) PhotoAccess.FULL else if (limited) PhotoAccess.LIMITED else PhotoAccess.NONE

                when {
                    details -> DetailsScreen(state, { details = false }, vm)
                    immichSetup -> ImmichSetupScreen(state, { immichSetup = false }, vm)
                    settings -> SettingsScreen(state, { settings = false }, { immichSetup = true }, vm)
                    else -> BackupScreen(
                        state = state,
                        access = access,
                        requestPermission = {
                            permission.launch(
                                if (Build.VERSION.SDK_INT >= 34) arrayOf(Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED)
                                else arrayOf(if (Build.VERSION.SDK_INT >= 33) Manifest.permission.READ_MEDIA_IMAGES else Manifest.permission.READ_EXTERNAL_STORAGE),
                            )
                        },
                        details = { details = true },
                        settings = { settings = true },
                        vm = vm,
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        lightOsKeys.unbind()
        super.onDestroy()
    }

    private inner class LightOsKeyDispatcher : ServiceConnection {
        private var service: IBinder? = null

        fun bind() {
            bindService(
                Intent(ACTION_BIND_SDK_SERVICE).setPackage(LIGHT_OS_PACKAGE),
                this,
                Context.BIND_AUTO_CREATE,
            )
        }

        fun unbind() {
            service = null
            runCatching { unbindService(this) }
        }

        fun forward(keyCode: Int, event: KeyEvent) {
            val binder = service ?: return
            lifecycleScope.launch(Dispatchers.IO) {
                val request = Parcel.obtain()
                val reply = Parcel.obtain()
                try {
                    request.writeInterfaceToken(ACTION_BIND_SDK_SERVICE)
                    request.writeString("DeviceKeyEvent")
                    request.writeString(
                        "{\"keyCode\":$keyCode,\"repeatCount\":${event.repeatCount},\"action\":${event.action},\"unicodeChar\":${event.unicodeChar},\"componentToRelaunch\":\"${componentName.flattenToString()}\"}",
                    )
                    request.writeString("no_auth")
                    binder.transact(SDK_REQUEST_TRANSACTION, request, reply, 0)
                    reply.readException()
                } catch (error: Exception) {
                    Log.w("PhotoBackup", "Unable to forward camera key to LightOS", error)
                } finally {
                    request.recycle()
                    reply.recycle()
                }
            }
        }

        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            this.service = service
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            service = null
        }
    }

    private companion object {
        const val ACTION_BIND_SDK_SERVICE = "com.thelightphone.sdk.action.BIND_SERVICE"
        const val LIGHT_OS_PACKAGE = "com.lightos"
        const val SDK_REQUEST_TRANSACTION = 1
    }
}
