package com.wsturgiss.lightimmich.ui

import android.app.Application
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo
import androidx.work.WorkManager
import com.wsturgiss.lightimmich.PhotoBackupApplication
import com.wsturgiss.lightimmich.backup.BackupScheduler
import com.wsturgiss.lightimmich.database.BackupStatus
import com.wsturgiss.lightimmich.database.BackupSummary
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.UUID

enum class ManualStatus { IDLE, STARTING, WAITING_FOR_NETWORK, RUNNING, SUCCEEDED, FAILED, AUTHORIZATION_EXPIRED }
enum class ConnectionStatus { IDLE, ATTEMPTING, CONNECTED, FAILED }
enum class ManualBackupNetwork(val label: String) { WIFI("Wi-Fi"), CELLULAR("over cellular") }

fun canStartManual(status: ManualStatus, cellularOverride: Boolean) =
    status !in setOf(ManualStatus.STARTING, ManualStatus.WAITING_FOR_NETWORK, ManualStatus.RUNNING) || cellularOverride

fun manualBackupNetwork(cellularAllowed: Boolean, wifiConnected: Boolean) =
    if (wifiConnected || !cellularAllowed) ManualBackupNetwork.WIFI else ManualBackupNetwork.CELLULAR

fun canStartConnection(status: ConnectionStatus) = status != ConnectionStatus.ATTEMPTING

fun manualStatusFor(state: WorkInfo.State, category: String? = null) = when (state) {
    WorkInfo.State.ENQUEUED, WorkInfo.State.BLOCKED -> ManualStatus.WAITING_FOR_NETWORK
    WorkInfo.State.RUNNING -> ManualStatus.RUNNING
    WorkInfo.State.SUCCEEDED -> ManualStatus.SUCCEEDED
    WorkInfo.State.FAILED -> if (category == "authorization_expired") ManualStatus.AUTHORIZATION_EXPIRED else ManualStatus.FAILED
    WorkInfo.State.CANCELLED -> ManualStatus.FAILED
}

data class BackupUiState(
    val connected: Boolean = false,
    val configurationError: String? = null,
    val connectionStatus: ConnectionStatus = ConnectionStatus.IDLE,
    val summary: BackupSummary = BackupSummary(),
    val counts: Map<BackupStatus, Int> = emptyMap(),
    val manualStatus: ManualStatus = ManualStatus.IDLE,
    val cellular: Boolean = false,
    val wifiConnected: Boolean = false,
    val periodic: Boolean = true,
    val periodicMinutes: Int = 30,
    val nextSyncMillis: Long? = null,
) {
    val running get() = manualStatus in setOf(ManualStatus.STARTING, ManualStatus.WAITING_FOR_NETWORK, ManualStatus.RUNNING)
}

private data class TransientState(
    val error: String? = null,
    val connectionStatus: ConnectionStatus = ConnectionStatus.IDLE,
    val manualStatus: ManualStatus = ManualStatus.IDLE,
)

class BackupViewModel(app: Application) : AndroidViewModel(app) {
    private val container = (app as PhotoBackupApplication).container
    private val transient = MutableStateFlow(TransientState())
    private val connectivity = app.getSystemService(ConnectivityManager::class.java)
    private val wifiConnected = MutableStateFlow(isWifiConnected())
    private var workObserver: Job? = null
    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) = updateWifiConnection()
        override fun onLost(network: Network) = updateWifiConnection()
        override fun onCapabilitiesChanged(network: Network, capabilities: NetworkCapabilities) = updateWifiConnection()
    }
    val state: StateFlow<BackupUiState> = combine(
        container.database.summary().observe(),
        container.database.records().counts(),
        container.settings.flow,
        transient,
        wifiConnected,
    ) { summary, counts, preferences, temporary, wifi ->
        BackupUiState(
            connected = container.immich.connected(),
            configurationError = temporary.error,
            connectionStatus = temporary.connectionStatus,
            summary = summary ?: BackupSummary(),
            counts = counts.associate { it.status to it.count },
            manualStatus = temporary.manualStatus,
            cellular = preferences.cellular,
            wifiConnected = wifi,
            periodic = preferences.periodic,
            periodicMinutes = preferences.periodicMinutes,
            nextSyncMillis = preferences.nextSyncMillis,
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), BackupUiState(connected = container.immich.connected()))

    init {
        connectivity.registerDefaultNetworkCallback(networkCallback)
    }

    fun scan() = viewModelScope.launch {
        runCatching { container.coordinator.discover() }
            .onFailure { Log.e("PhotoBackup", "scan failed", it) }
    }

    fun backUpNow() {
        val network = manualBackupNetwork(state.value.cellular, state.value.wifiConnected)
        if (!canStartManual(state.value.manualStatus, network == ManualBackupNetwork.CELLULAR)) return
        transient.value = transient.value.copy(manualStatus = ManualStatus.STARTING, error = null)
        viewModelScope.launch {
            try {
                container.settings.armAutomatic()
                observeWork(BackupScheduler.now(getApplication(), network == ManualBackupNetwork.CELLULAR))
            } catch (error: Exception) {
                Log.e("PhotoBackupWorker", "manual enqueue failed", error)
                transient.value = transient.value.copy(manualStatus = ManualStatus.FAILED)
            }
        }
    }

    fun stop() {
        BackupScheduler.stopManual(getApplication())
        transient.value = transient.value.copy(manualStatus = ManualStatus.IDLE)
    }

    fun cellular(value: Boolean) = viewModelScope.launch {
        container.settings.cellular(value)
        container.settings.nextSync(BackupScheduler.periodic(getApplication(), value, state.value.periodic, state.value.periodicMinutes, rescheduleFromNow = true))
    }

    fun periodic(value: Boolean) = viewModelScope.launch {
        container.settings.periodic(value)
        container.settings.nextSync(BackupScheduler.periodic(getApplication(), state.value.cellular, value, state.value.periodicMinutes, rescheduleFromNow = true))
    }

    fun periodicMinutes(value: Int) = viewModelScope.launch {
        container.settings.periodicMinutes(value)
        container.settings.nextSync(BackupScheduler.periodic(getApplication(), state.value.cellular, state.value.periodic, value, rescheduleFromNow = true))
    }

    fun configureImmich(baseUrl: String, apiKey: String, allowHttp: Boolean) {
        if (!canStartConnection(transient.value.connectionStatus)) return
        transient.value = transient.value.copy(error = null, connectionStatus = ConnectionStatus.ATTEMPTING)
        viewModelScope.launch {
        runCatching { container.immich.configure(baseUrl, apiKey, allowHttp) }
            .onSuccess {
                container.settings.armAutomatic()
                transient.value = transient.value.copy(error = null, connectionStatus = ConnectionStatus.CONNECTED)
            }
            .onFailure {
                transient.value = transient.value.copy(
                    error = it.message ?: "Unable to connect to Immich",
                    connectionStatus = ConnectionStatus.FAILED,
                )
            }
        }
    }

    fun requeueImmich() = viewModelScope.launch {
        if (!state.value.running) container.database.records().requeueAll(System.currentTimeMillis())
    }

    fun retry() = viewModelScope.launch {
        container.database.records().retryFailed()
        backUpNow()
    }

    fun disconnect() = viewModelScope.launch {
        container.immich.disconnect()
        transient.value = TransientState()
    }

    override fun onCleared() {
        connectivity.unregisterNetworkCallback(networkCallback)
        super.onCleared()
    }

    private fun updateWifiConnection() {
        wifiConnected.value = isWifiConnected()
    }

    private fun isWifiConnected() = connectivity.activeNetwork?.let(connectivity::getNetworkCapabilities)
        ?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true

    private fun observeWork(id: UUID) {
        workObserver?.cancel()
        workObserver = viewModelScope.launch {
            WorkManager.getInstance(getApplication()).getWorkInfoByIdFlow(id).filterNotNull().collect { info ->
                transient.value = transient.value.copy(manualStatus = manualStatusFor(info.state, info.outputData.getString("category")))
            }
        }
    }
}
