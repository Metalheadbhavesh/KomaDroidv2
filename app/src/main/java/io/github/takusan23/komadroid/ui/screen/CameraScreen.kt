package io.github.takusan23.komadroid.ui.screen

import android.app.Activity
import android.content.pm.ActivityInfo
import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.LocalLifecycleOwner
import io.github.takusan23.komadroid.KomaDroidCameraManager
import io.github.takusan23.komadroid.tool.CameraGeometryHelper
import io.github.takusan23.komadroid.tool.DataStoreTool
import io.github.takusan23.komadroid.ui.components.CameraControlOverlay
import io.github.takusan23.komadroid.ui.components.ComposeSurfaceView
import io.github.takusan23.komadroid.ui.components.ErrorDialog
import io.github.takusan23.komadroid.ui.components.ScreenRotateType
import io.github.takusan23.komadroid.ui.screen.setting.SettingSheet
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

/** カメラ画面 */
@Composable
fun CameraScreen(onNavigation: (MainScreenNavigation) -> Unit) {
    val context = LocalContext.current
    val lifecycle = LocalLifecycleOwner.current
    val configuration = LocalConfiguration.current
    val scope = rememberCoroutineScope()
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current
    val isLandScape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    // カメラとプレビュー、撮影、録画を司るクラス
    val komaDroidCameraManager = remember { KomaDroidCameraManager(context, lifecycle.lifecycle) }
    DisposableEffect(key1 = Unit) {
        onDispose { komaDroidCameraManager.destroy() }
    }

    val zoomData = komaDroidCameraManager.cameraZoomDataFlow.collectAsState()
    val cameraSettingData = komaDroidCameraManager.cameraSettingFlow.collectAsState(initial = null)
    val isVideoRecording = komaDroidCameraManager.isVideoRecordingFlow.collectAsState()
    val errorOrNull = komaDroidCameraManager.errorFlow.collectAsState()
    val captureMode = komaDroidCameraManager.captureModeFlow.collectAsState()

    val scaleState = komaDroidCameraManager.scaleFlow.collectAsState()
    val xPosState = komaDroidCameraManager.xPosFlow.collectAsState()
    val yPosState = komaDroidCameraManager.yPosFlow.collectAsState()

    val currentScreenRotateType = remember { mutableStateOf(ScreenRotateType.UnLockScreenRotation) }
    val isSettingOpen = remember { mutableStateOf(false) }

    // 画面回転、ロックするとか
    LaunchedEffect(key1 = currentScreenRotateType.value) {
        (context as? Activity)?.requestedOrientation = when (currentScreenRotateType.value) {
            ScreenRotateType.BlockRotationRequest -> ActivityInfo.SCREEN_ORIENTATION_LOCKED
            ScreenRotateType.UnLockScreenRotation -> ActivityInfo.SCREEN_ORIENTATION_SENSOR
            ScreenRotateType.LockScreenRotation -> if (configuration.orientation == Configuration.ORIENTATION_LANDSCAPE) ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE else ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        }
    }

    // エラー
    if (errorOrNull.value != null) {
        ErrorDialog(
            errorType = errorOrNull.value!!,
            onDismiss = { komaDroidCameraManager.closeError() }
        )
    }

    // 設定を開くか
    if (cameraSettingData.value != null && isSettingOpen.value) {
        val currentSettingData = remember { mutableStateOf(cameraSettingData.value!!) }
        SettingSheet(
            onDismiss = {
                isSettingOpen.value = false
                scope.launch { DataStoreTool.writeData(context, currentSettingData.value) }
            },
            settingData = currentSettingData.value,
            onSettingUpdate = { currentSettingData.value = it },
            onNavigation = onNavigation
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .align(Alignment.Center)
                .then(
                    if (cameraSettingData.value != null) {
                        Modifier.aspectRatio(
                            cameraSettingData.value!!
                                .let { if (isLandScape) it.highestResolution.landscape else it.highestResolution.portrait }
                                .let { size -> size.width / size.height.toFloat() }
                        )
                    } else Modifier
                )
                .fillMaxSize()
        ) {
            val containerWidthPx = constraints.maxWidth.toFloat()
            val containerHeightPx = constraints.maxHeight.toFloat()

            // Render SurfaceView for Camera Preview (No gesture detectors here)
            ComposeSurfaceView(
                modifier = Modifier.fillMaxSize(),
                onCreateSurface = { surfaceHolder -> komaDroidCameraManager.setPreviewSurfaceHolder(surfaceHolder) },
                onSizeChanged = { _, _ -> /* do nothing */ },
                onDestroySurface = { komaDroidCameraManager.setPreviewSurfaceHolder(null) }
            )

            // Calculate exact bounding rectangle using shared CameraGeometryHelper
            if (containerWidthPx > 0f && containerHeightPx > 0f) {
                val windowRect = CameraGeometryHelper.calculateFloatingWindowRect(
                    containerWidth = containerWidthPx,
                    containerHeight = containerHeightPx,
                    scale = scaleState.value,
                    xPos = xPosState.value,
                    yPos = yPosState.value,
                    isLandscape = isLandScape
                )

                Box(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .offset {
                            IntOffset(windowRect.left.roundToInt(), windowRect.top.roundToInt())
                        }
                        .size(
                            width = with(density) { windowRect.width.toDp() },
                            height = with(density) { windowRect.height.toDp() }
                        )
                        .border(BorderStroke(1.5.dp, Color.White.copy(alpha = 0.8f)), RoundedCornerShape(12.dp))
                        .pointerInput(isLandScape, containerWidthPx, containerHeightPx) {
                            detectTransformGestures { _, pan, zoom, _ ->
                                val newScale = (komaDroidCameraManager.scale * zoom).coerceIn(0.2f, 0.8f)
                                komaDroidCameraManager.scale = newScale

                                val dx = if (isLandScape) (-2f * pan.y / containerHeightPx) else (2f * pan.x / containerWidthPx)
                                val dy = if (isLandScape) (-2f * pan.x / containerWidthPx) else (-2f * pan.y / containerHeightPx)

                                val (clampedX, clampedY) = CameraGeometryHelper.clampPosition(
                                    xPos = komaDroidCameraManager.xPos + dx,
                                    yPos = komaDroidCameraManager.yPos + dy,
                                    scale = newScale
                                )
                                komaDroidCameraManager.xPos = clampedX
                                komaDroidCameraManager.yPos = clampedY
                            }
                        }
                )
            }
        }

        // Pixel-inspired Camera Control Overlay
        CameraControlOverlay(
            currentCaptureMode = captureMode.value,
            onCaptureModeChange = { mode -> komaDroidCameraManager.switchCaptureMode(mode) },
            onShutterClick = {
                scope.launch {
                    when (captureMode.value) {
                        KomaDroidCameraManager.CaptureMode.PICTURE -> {
                            komaDroidCameraManager.awaitTakePicture()
                        }
                        KomaDroidCameraManager.CaptureMode.VIDEO -> {
                            if (isVideoRecording.value) {
                                komaDroidCameraManager.awaitStopRecordVideo()
                                currentScreenRotateType.value = ScreenRotateType.UnLockScreenRotation
                            } else {
                                komaDroidCameraManager.startRecordVideo()
                                currentScreenRotateType.value = ScreenRotateType.BlockRotationRequest
                            }
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        }
                    }
                }
            },
            onFlipClick = { komaDroidCameraManager.isFlip = !komaDroidCameraManager.isFlip },
            onSettingButton = { isSettingOpen.value = !isSettingOpen.value },
            screenRotateType = currentScreenRotateType.value,
            onScreenRotationClick = {
                currentScreenRotateType.value = when (currentScreenRotateType.value) {
                    ScreenRotateType.BlockRotationRequest -> ScreenRotateType.BlockRotationRequest
                    ScreenRotateType.UnLockScreenRotation -> ScreenRotateType.LockScreenRotation
                    ScreenRotateType.LockScreenRotation -> ScreenRotateType.UnLockScreenRotation
                }
            },
            zoomData = zoomData.value,
            onZoomChange = { komaDroidCameraManager.updateZoomData(it) },
            isVideoRecording = isVideoRecording.value
        )
    }
}
