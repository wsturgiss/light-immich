package com.wsturgiss.lightimmich.ui

import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import com.wsturgiss.lightimmich.BuildConfig
import com.wsturgiss.lightimmich.database.BackupStatus
import com.wsturgiss.lightimmich.immich.ImmichSetupQr
import com.wsturgiss.lightimmich.settings.PERIODIC_FREQUENCY_MINUTES
import com.thelightphone.sdk.ui.*

enum class PhotoAccess { NONE, LIMITED, FULL }
private enum class SetupField { SERVER_URL, API_KEY }

@Composable
fun PhotoBackupTheme(content: @Composable () -> Unit) {
    val colors by LightThemeController.colors.collectAsState()
    LightTheme(colors = colors, content = content)
}

@Composable
private fun ScreenFrame(
    title: String? = null,
    leftButton: LightTopBarButton? = null,
    bottomItems: List<LightBottomBarItem?> = emptyList(),
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        Modifier
            .fillMaxSize()
            .background(LightThemeTokens.colors.background),
    ) {
        if (title != null) {
            LightTopBar(
                leftButton = leftButton,
                center = LightTopBarCenter.Text(title),
            )
        }
        LightScrollView(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            scrollBarPosition = LightScrollBarPosition.Inside,
        ) {
            Column(
                Modifier
                    .padding(horizontal = 2f.gridUnitsAsDp(), vertical = 1.25f.gridUnitsAsDp()),
                content = content,
            )
        }
        if (bottomItems.isNotEmpty()) LightBottomBar(bottomItems)
    }
}

@Composable
private fun SectionLabel(text: String) {
    LightText(text, LightTextVariant.Detail)
    Spacer(Modifier.height(.12f.gridUnitsAsDp()))
}

@Composable
private fun Value(text: String, monospace: Boolean = false) {
    LightText(text, LightTextVariant.Heading, monospace = monospace)
}

@Composable
private fun InformationRow(
    label: String,
    value: String,
    onClick: (() -> Unit)? = null,
    trailingIconSize: Float = .75f,
) {
    Column(
        Modifier
            .fillMaxWidth()
            .then(
                if (onClick != null) Modifier.lightClickable(onClickLabel = "$label: $value", onClick = onClick)
                else Modifier,
            )
            .padding(vertical = .85f.gridUnitsAsDp())
            .semantics { contentDescription = "$label, $value" },
    ) {
        SectionLabel(label)
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.weight(1f)) { Value(value) }
            if (onClick != null) LightIcon(LightIcons.ARROW_RIGHT, size = trailingIconSize, contentDescription = null)
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .lightClickable(onClickLabel = "$label, ${if (checked) "on" else "off"}", onClick = onClick)
            .padding(vertical = .85f.gridUnitsAsDp())
            .semantics { contentDescription = "$label, ${if (checked) "on" else "off"}" },
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LightIcon(
            // The Light SDK names these assets from the inverse-theme convention.
            // Display the knob in the familiar left=off, right=on direction here.
            icon = if (checked) LightIcons.TOGGLE_OFF else LightIcons.TOGGLE_ON,
            size = 1.5f,
            contentDescription = null,
        )
        Spacer(Modifier.width(.75f.gridUnitsAsDp()))
        LightText(label, LightTextVariant.Heading)
    }
}

private fun frequencyLabel(minutes: Int) = when (minutes) {
    15 -> "Every 15 minutes"
    30 -> "Every 30 minutes"
    60 -> "Every hour"
    360 -> "Every 6 hours"
    1440 -> "Daily"
    else -> "Every 30 minutes"
}

@Composable
private fun FrequencyRow(minutes: Int, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .lightClickable(
                onClickLabel = "${frequencyLabel(minutes)}, ${if (selected) "selected" else "not selected"}",
                onClick = onClick,
            )
            .padding(start = 2.25f.gridUnitsAsDp(), top = .4f.gridUnitsAsDp(), bottom = .4f.gridUnitsAsDp()),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LightIcon(
            icon = if (selected) LightIcons.SELECT_ON else LightIcons.SELECT_OFF,
            size = .7f,
            contentDescription = null,
        )
        Spacer(Modifier.width(.55f.gridUnitsAsDp()))
        LightText(frequencyLabel(minutes), LightTextVariant.Copy)
    }
}

@Composable
private fun ActionRow(label: String, icon: LightIconConfiguration? = null, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .lightClickable(onClickLabel = label, onClick = onClick)
            .padding(vertical = .85f.gridUnitsAsDp()),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        icon?.let {
            LightIcon(it, size = 1.5f, contentDescription = null)
            Spacer(Modifier.width(.5f.gridUnitsAsDp()))
        }
        LightText(label, LightTextVariant.Heading)
    }
}

@Composable
private fun NavigationRow(label: String, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .lightClickable(onClickLabel = label, onClick = onClick)
            .padding(vertical = .85f.gridUnitsAsDp()),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        LightText(label, LightTextVariant.Heading, modifier = Modifier.weight(1f))
        LightIcon(LightIcons.ARROW_RIGHT, size = 1.5f, contentDescription = null)
    }
}

@Composable
private fun BodyMessage(title: String, message: String? = null) {
    Spacer(Modifier.height(1f.gridUnitsAsDp()))
    LightText(title, LightTextVariant.Heading)
    if (message != null) {
        Spacer(Modifier.height(.75f.gridUnitsAsDp()))
        LightText(message, LightTextVariant.Paragraph, lighten = true)
    }
}

private fun waitingCount(state: BackupUiState) = state.counts
    .filterKeys {
        it in setOf(
            BackupStatus.DISCOVERED,
            BackupStatus.PENDING,
            BackupStatus.RETRYABLE_FAILURE,
            BackupStatus.AWAITING_MEDIA_CREATION,
        )
    }
    .values.sum()

private fun failedCount(state: BackupUiState) = (state.counts[BackupStatus.RETRYABLE_FAILURE] ?: 0) + (state.counts[BackupStatus.PERMANENT_FAILURE] ?: 0)

internal fun statusText(state: BackupUiState, waiting: Int): String {
    val failed = failedCount(state)
    return when {
        state.summary.operation == "Scanning" -> "Scanning photos"
        state.summary.operation == "Syncing" -> "Syncing photos"
        failed > 0 -> "$failed ${if (failed == 1) "photo" else "photos"} failed"
        waiting > 0 -> "$waiting ${if (waiting == 1) "photo" else "photos"} waiting"
        else -> when (state.manualStatus) {
            ManualStatus.STARTING -> "Starting backup"
            ManualStatus.WAITING_FOR_NETWORK -> "Waiting for network"
            ManualStatus.RUNNING -> "Backing up"
            ManualStatus.FAILED -> "Backup failed"
            ManualStatus.AUTHORIZATION_EXPIRED -> "Account connection expired"
            ManualStatus.IDLE, ManualStatus.SUCCEEDED -> "In sync"
        }
    }
}

@Composable
fun BackupScreen(
    state: BackupUiState,
    access: PhotoAccess,
    requestPermission: () -> Unit,
    details: () -> Unit,
    settings: () -> Unit,
    vm: BackupViewModel,
) {
    val waiting = waitingCount(state)
    val bottomAction = when {
        access == PhotoAccess.LIMITED -> LightBarButton.Text("Allow all photo access", onClick = requestPermission)
        access == PhotoAccess.NONE -> LightBarButton.Text("Allow photo access", onClick = requestPermission)
        state.running -> LightBarButton.Text("Stop backup", onClick = vm::stop)
        else -> null
    }

    ScreenFrame(bottomItems = listOfNotNull(bottomAction)) {
        val manualNetwork = manualBackupNetwork(state.cellular, state.wifiConnected)
        when {
            access == PhotoAccess.LIMITED -> BodyMessage(
                "Limited photo access",
                "Automatic backup requires access to all photos in the Light and Screenshots folders.",
            )

            access == PhotoAccess.NONE -> BodyMessage(
                "Photo access required",
                "Photo Backup needs full permission to read camera photos so it can upload them.",
            )

            !state.connected -> {
                BodyMessage(
                    "Immich not connected",
                    state.configurationError ?: "Configure your Immich server and API key in Settings to begin automatic backup.",
                )
            }

            else -> {
                InformationRow("Status", statusText(state, waiting), onClick = details, trailingIconSize = 1.5f)
                if (state.manualStatus == ManualStatus.IDLE && state.periodic) {
                    state.nextSyncMillis?.let { InformationRow("Approximate next refresh", formatTime(it)) }
                }
                if (!state.running) {
                    ActionRow("Back up now (${manualNetwork.label})", LightIcons.REFRESH, vm::backUpNow)
                    ActionRow("Re-queue all photos", LightIcons.REFRESH, vm::requeueImmich)
                    LightText("Requeues every local photo. Immich detects duplicates.", LightTextVariant.Detail, lighten = true)
                }
                if (failedCount(state) > 0) ActionRow("Retry failed", LightIcons.REFRESH, vm::retry)
            }
        }
        NavigationRow("Settings", settings)
    }
}

@Composable
fun SettingsScreen(state: BackupUiState, back: () -> Unit, configureImmich: () -> Unit, vm: BackupViewModel) {
    ScreenFrame(
        title = "Settings",
        leftButton = LightBarButton.LightIcon(LightIcons.BACK, onClick = back),
    ) {
        ToggleRow("Back up over cellular", state.cellular) {
            vm.cellular(!state.cellular)
        }
        ToggleRow("Periodic backup", state.periodic) {
            vm.periodic(!state.periodic)
        }
        if (state.periodic) {
            PERIODIC_FREQUENCY_MINUTES.forEach { minutes ->
                FrequencyRow(minutes, state.periodicMinutes == minutes) {
                    vm.periodicMinutes(minutes)
                }
            }
        }
        Spacer(Modifier.height(.8f.gridUnitsAsDp()))
        if (state.connected) {
            InformationRow("Account", "Connected")
            ActionRow("Disconnect account", onClick = vm::disconnect)
        } else {
            InformationRow("Account", "Not connected")
            ActionRow("Connect Immich", onClick = configureImmich)
        }
    }
}

internal data class SetupForm(val serverUrl: String = "", val apiKey: String = "", val allowHttp: Boolean = false) {
    /** Leaves the API key out, so a logged or printed SetupForm does not leak it. */
    override fun toString() = "SetupForm(serverUrl=$serverUrl, apiKey=<redacted>, allowHttp=$allowHttp)"
}

internal data class SetupScanOutcome(val form: SetupForm, val message: String)

/**
 * Applies a scanned QR code to the setup form. A valid setup code replaces the server URL and
 * API key, and turns on "Allow unencrypted HTTP" when its URL is http://. Anything else leaves
 * the form as it was and returns the reason as the message.
 */
internal fun applySetupScan(form: SetupForm, raw: String): SetupScanOutcome =
    when (val result = ImmichSetupQr.parse(raw)) {
        is ImmichSetupQr.ParseResult.Success -> {
            val config = result.config
            SetupScanOutcome(
                SetupForm(config.url, config.apiKey, form.allowHttp || config.usesHttp),
                if (config.usesHttp) "Setup code scanned. It uses unencrypted HTTP. Check the server URL, then tap Connect."
                else "Setup code scanned. Check the server URL, then tap Connect.",
            )
        }
        is ImmichSetupQr.ParseResult.Failure -> SetupScanOutcome(form, result.reason)
    }

@Composable
@OptIn(ExperimentalFoundationApi::class)
fun ImmichSetupScreen(state: BackupUiState, back: () -> Unit, vm: BackupViewModel) {
    var serverUrl by remember { mutableStateOf("") }
    var apiKey by remember { mutableStateOf("") }
    var allowHttp by remember { mutableStateOf(false) }
    var editing by remember { mutableStateOf<SetupField?>(null) }
    var scanning by remember { mutableStateOf(false) }
    var scanMessage by remember { mutableStateOf<String?>(null) }
    val connecting = state.connectionStatus == ConnectionStatus.ATTEMPTING
    val errorRequester = remember { BringIntoViewRequester() }
    LaunchedEffect(state.configurationError) {
        if (state.configurationError != null) errorRequester.bringIntoView()
    }
    editing?.let { field ->
        LightKeyboardEditor(
            title = if (field == SetupField.SERVER_URL) "Server URL" else "API key",
            initialValue = if (field == SetupField.SERVER_URL) serverUrl else apiKey,
            password = field == SetupField.API_KEY,
            onSubmit = { value ->
                if (field == SetupField.SERVER_URL) serverUrl = value else apiKey = value
                editing = null
            },
            onBack = { editing = null },
        )
        return
    }
    if (scanning) {
        QrScannerScreen(
            title = "Scan setup code",
            onScanned = { raw ->
                val outcome = applySetupScan(SetupForm(serverUrl, apiKey, allowHttp), raw)
                serverUrl = outcome.form.serverUrl
                apiKey = outcome.form.apiKey
                allowHttp = outcome.form.allowHttp
                scanMessage = outcome.message
                scanning = false
            },
            onBack = { scanning = false },
        )
        return
    }
    ScreenFrame(
        title = "Connect Immich",
        leftButton = LightBarButton.LightIcon(LightIcons.BACK, onClick = back),
        bottomItems = listOf(
            when (state.connectionStatus) {
                ConnectionStatus.ATTEMPTING -> LightBarButton.Text("Connecting...", onClick = null)
                ConnectionStatus.CONNECTED -> LightBarButton.Text("Done", onClick = back)
                else -> LightBarButton.Text("Connect", onClick = { vm.configureImmich(serverUrl, apiKey, allowHttp) })
            },
        ),
    ) {
        BodyMessage("Immich server", "Enter your Immich server URL and an API key from its API Keys settings, or scan a setup code.")
        Spacer(Modifier.height(.8f.gridUnitsAsDp()))
        ActionRow("Scan setup code", onClick = { if (!connecting) { scanMessage = null; scanning = true } })
        scanMessage?.let { LightText(it, LightTextVariant.Detail, lighten = true) }
        Spacer(Modifier.height(.6f.gridUnitsAsDp()))
        InformationRow("Server URL", serverUrl.ifBlank { "Not set" }, onClick = if (connecting) null else { { editing = SetupField.SERVER_URL } })
        Spacer(Modifier.height(.6f.gridUnitsAsDp()))
        InformationRow("API key", if (apiKey.isBlank()) "Not set" else "Set", onClick = if (connecting) null else { { editing = SetupField.API_KEY } })
        Spacer(Modifier.height(.8f.gridUnitsAsDp()))
        ToggleRow("Allow unencrypted HTTP", allowHttp) { if (!connecting) allowHttp = !allowHttp }
        if (allowHttp) LightText("HTTP sends your API key and photos without encryption. Use it only on a trusted local network.", LightTextVariant.Detail, lighten = true)
        if (connecting) {
            Spacer(Modifier.height(.8f.gridUnitsAsDp()))
            LightText("Attempting to connect...", LightTextVariant.Detail, lighten = true)
        }
        if (state.connectionStatus == ConnectionStatus.CONNECTED) {
            Spacer(Modifier.height(.8f.gridUnitsAsDp()))
            LightText("Connected to Immich.", LightTextVariant.Detail, lighten = true)
        }
        state.configurationError?.let { error ->
            Spacer(Modifier.height(.8f.gridUnitsAsDp()))
            LightText(error, LightTextVariant.Detail, lighten = true, modifier = Modifier.bringIntoViewRequester(errorRequester))
        }
    }
}

fun formatDate(value: Long): String = java.text.DateFormat
    .getDateTimeInstance(java.text.DateFormat.MEDIUM, java.text.DateFormat.SHORT)
    .format(java.util.Date(value))

fun formatTime(value: Long): String = java.text.DateFormat
    .getTimeInstance(java.text.DateFormat.SHORT)
    .format(java.util.Date(value))

@Composable
fun DetailsScreen(state: BackupUiState, back: () -> Unit, vm: BackupViewModel) {
    ScreenFrame(
        title = "Sync activity",
        leftButton = LightBarButton.LightIcon(LightIcons.BACK, onClick = back),
        bottomItems = if (failedCount(state) > 0) listOf(LightBarButton.Text("Retry failed", onClick = vm::retry)) else emptyList(),
    ) {
        InformationRow("Photos waiting", waitingCount(state).toString())
        InformationRow(
            "Failed",
            ((state.counts[BackupStatus.RETRYABLE_FAILURE] ?: 0) +
                (state.counts[BackupStatus.PERMANENT_FAILURE] ?: 0)).toString(),
        )
        InformationRow("Backed up", (state.counts[BackupStatus.UPLOADED] ?: 0).toString())
        InformationRow("Last scan", state.summary.lastScanMillis?.let(::formatDate) ?: "Not yet")
        InformationRow("Last error", state.summary.lastError ?: "None")
        Spacer(Modifier.height(1f.gridUnitsAsDp()))
        SectionLabel("Diagnostics")
        LightText(
            "App ${BuildConfig.VERSION_NAME}\n" +
                "Android ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})\n" +
                "Path categories: ${state.summary.pathCategories.ifBlank { "none" }}",
            LightTextVariant.Detail,
            lighten = true,
        )
        Spacer(Modifier.height(1f.gridUnitsAsDp()))
    }
}
