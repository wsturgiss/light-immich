package com.wsturgiss.lightimmich.ui

import android.Manifest
import android.content.pm.PackageManager
import android.view.View
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageAnalysis
import androidx.camera.mlkit.vision.MlKitAnalyzer
import androidx.camera.view.CameraController
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.google.mlkit.vision.barcode.BarcodeScannerOptions
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.barcode.common.Barcode
import com.thelightphone.sdk.ui.LightBarButton
import com.thelightphone.sdk.ui.LightIcons
import com.thelightphone.sdk.ui.LightText
import com.thelightphone.sdk.ui.LightTextVariant
import com.thelightphone.sdk.ui.LightThemeTokens
import com.thelightphone.sdk.ui.LightTopBar
import com.thelightphone.sdk.ui.LightTopBarCenter
import com.thelightphone.sdk.ui.gridUnitsAsDp
import java.util.concurrent.atomic.AtomicBoolean

private enum class CameraAccess { CHECKING, GRANTED, DENIED }

/**
 * Full-screen QR scanner: camera preview with a viewfinder, and a top bar with Back.
 * Requests the CAMERA permission the first time it opens. Calls [onScanned] once, with the
 * first QR code's text; the caller closes the scanner.
 *
 * Layout and camera handling follow the Light SDK's `LightCodeScanner` (CameraX + ML Kit).
 */
@Composable
fun QrScannerScreen(title: String, onScanned: (String) -> Unit, onBack: () -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val colors = LightThemeTokens.colors
    var access by remember { mutableStateOf(CameraAccess.CHECKING) }
    val permission = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        access = if (granted) CameraAccess.GRANTED else CameraAccess.DENIED
    }
    LaunchedEffect(Unit) {
        if (ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            access = CameraAccess.GRANTED
        } else {
            permission.launch(Manifest.permission.CAMERA)
        }
    }
    val scannedOnce = remember { AtomicBoolean(false) }
    val onScannedState = rememberUpdatedState(onScanned)
    BackHandler(onBack = onBack)

    Box(Modifier.fillMaxSize().background(colors.background)) {
        if (access == CameraAccess.GRANTED) {
            QrCameraPreview(
                lifecycleOwner = lifecycleOwner,
                onQrCode = { value -> if (scannedOnce.compareAndSet(false, true)) onScannedState.value(value) },
                modifier = Modifier.fillMaxSize(),
            )
            QrViewfinderOverlay(frameColor = colors.content, scrimColor = Color.Black.copy(alpha = 0.55f), modifier = Modifier.fillMaxSize())
        }
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.fillMaxWidth().background(colors.background)) {
                LightTopBar(
                    leftButton = LightBarButton.LightIcon(LightIcons.BACK, onClick = onBack),
                    center = LightTopBarCenter.Text(title),
                    modifier = Modifier.padding(bottom = 1f.gridUnitsAsDp()),
                )
            }
            if (access == CameraAccess.DENIED) {
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    LightText(
                        "Camera permission is required to scan a setup code. You can still enter the server URL and API key by hand.",
                        LightTextVariant.Copy,
                        align = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 2f.gridUnitsAsDp()),
                    )
                }
            }
        }
    }
}

@Composable
private fun QrCameraPreview(lifecycleOwner: LifecycleOwner, onQrCode: (String) -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val mainExecutor = remember { ContextCompat.getMainExecutor(context) }
    val onQrCodeState = rememberUpdatedState(onQrCode)
    val barcodeScanner = remember {
        BarcodeScanning.getClient(BarcodeScannerOptions.Builder().setBarcodeFormats(Barcode.FORMAT_QR_CODE).build())
    }
    val cameraController = remember {
        LifecycleCameraController(context).apply {
            cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
            setEnabledUseCases(CameraController.IMAGE_ANALYSIS)
        }
    }

    DisposableEffect(lifecycleOwner, cameraController, barcodeScanner) {
        val analyzer = MlKitAnalyzer(listOf(barcodeScanner), ImageAnalysis.COORDINATE_SYSTEM_VIEW_REFERENCED, mainExecutor) { result ->
            if (result.getThrowable(barcodeScanner) != null) return@MlKitAnalyzer
            val value = result.getValue(barcodeScanner)
                ?.firstNotNullOfOrNull { barcode -> (barcode.rawValue ?: barcode.displayValue)?.takeIf { it.isNotBlank() } }
                ?: return@MlKitAnalyzer
            onQrCodeState.value(value)
        }
        cameraController.setImageAnalysisAnalyzer(mainExecutor, analyzer)
        onDispose {
            cameraController.clearImageAnalysisAnalyzer()
            cameraController.unbind()
            barcodeScanner.close()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { viewContext ->
            PreviewView(viewContext).apply {
                scaleType = PreviewView.ScaleType.FILL_CENTER
                implementationMode = PreviewView.ImplementationMode.COMPATIBLE
                controller = cameraController
                addOnAttachStateChangeListener(
                    object : View.OnAttachStateChangeListener {
                        override fun onViewAttachedToWindow(view: View) = bindCamera(cameraController, lifecycleOwner)
                        override fun onViewDetachedFromWindow(view: View) = cameraController.unbind()
                    },
                )
            }
        },
        update = { previewView ->
            if (previewView.isAttachedToWindow) previewView.post { bindCamera(cameraController, lifecycleOwner) }
        },
    )
}

private fun bindCamera(cameraController: LifecycleCameraController, lifecycleOwner: LifecycleOwner) {
    runCatching { cameraController.bindToLifecycle(lifecycleOwner) }
}

@Composable
private fun QrViewfinderOverlay(frameColor: Color, scrimColor: Color, modifier: Modifier = Modifier, frameSizeFraction: Float = 0.62f) {
    Canvas(modifier = modifier) {
        val frameSize = size.minDimension * frameSizeFraction
        val left = (size.width - frameSize) / 2f
        val top = (size.height - frameSize) / 2f
        val right = left + frameSize
        val bottom = top + frameSize
        drawRect(scrimColor, topLeft = Offset.Zero, size = Size(size.width, top))
        drawRect(scrimColor, topLeft = Offset(0f, bottom), size = Size(size.width, size.height - bottom))
        drawRect(scrimColor, topLeft = Offset(0f, top), size = Size(left, frameSize))
        drawRect(scrimColor, topLeft = Offset(right, top), size = Size(size.width - right, frameSize))
        drawRoundRect(frameColor, topLeft = Offset(left, top), size = Size(frameSize, frameSize), cornerRadius = CornerRadius(8f, 8f), style = Stroke(width = 3f))
    }
}
