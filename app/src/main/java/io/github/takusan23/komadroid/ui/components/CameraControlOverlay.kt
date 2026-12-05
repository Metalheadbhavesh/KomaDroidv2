package io.github.takusan23.komadroid.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import io.github.takusan23.komadroid.KomaDroidCameraManager
import kotlinx.coroutines.delay

private enum class OpenZoomSliderState {
    FrontCameraZoom,
    BackCameraZoom
}

private const val ZoomSliderTimeoutMs = 3_000L

@Composable
fun CameraControlOverlay(
    modifier: Modifier = Modifier,
    currentCaptureMode: KomaDroidCameraManager.CaptureMode,
    screenRotateType: ScreenRotateType,
    zoomData: KomaDroidCameraManager.CameraZoomData,
    onCaptureModeChange: (KomaDroidCameraManager.CaptureMode) -> Unit,
    onShutterClick: () -> Unit,
    onFlipClick: () -> Unit,
    onSettingButton: () -> Unit,
    onScreenRotationClick: () -> Unit,
    onZoomChange: (KomaDroidCameraManager.CameraZoomData) -> Unit,
    isVideoRecording: Boolean
) {
    val isLandscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE

    Box(
        modifier = modifier
            .systemBarsPadding()
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Top Bar: Recording indicator & Settings
        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isVideoRecording) {
                Surface(
                    color = Color.Red.copy(alpha = 0.8f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        text = "● REC",
                        color = Color.White,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            } else {
                Box {}
            }

            SettingButton(onClick = onSettingButton)
        }

        if (isLandscape) {
            Landscape(
                modifier = Modifier.align(Alignment.CenterEnd),
                currentCaptureMode = currentCaptureMode,
                onCaptureModeChange = onCaptureModeChange,
                onShutterClick = onShutterClick,
                onFlipClick = onFlipClick,
                screenRotateType = screenRotateType,
                onScreenRotationClick = onScreenRotationClick,
                zoomData = zoomData,
                onZoomChange = onZoomChange,
                isVideoRecording = isVideoRecording
            )
        } else {
            Portrait(
                modifier = Modifier.align(Alignment.BottomCenter),
                currentCaptureMode = currentCaptureMode,
                onCaptureModeChange = onCaptureModeChange,
                onShutterClick = onShutterClick,
                onFlipClick = onFlipClick,
                screenRotateType = screenRotateType,
                onScreenRotationClick = onScreenRotationClick,
                zoomData = zoomData,
                onZoomChange = onZoomChange,
                isVideoRecording = isVideoRecording
            )
        }
    }
}

@Composable
private fun Portrait(
    modifier: Modifier = Modifier,
    currentCaptureMode: KomaDroidCameraManager.CaptureMode,
    screenRotateType: ScreenRotateType,
    zoomData: KomaDroidCameraManager.CameraZoomData,
    onCaptureModeChange: (KomaDroidCameraManager.CaptureMode) -> Unit,
    onShutterClick: () -> Unit,
    onFlipClick: () -> Unit,
    onScreenRotationClick: () -> Unit,
    onZoomChange: (KomaDroidCameraManager.CameraZoomData) -> Unit,
    isVideoRecording: Boolean
) {
    val openZoomSliderOrNull = remember { mutableStateOf<OpenZoomSliderState?>(null) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (openZoomSliderOrNull.value != null) {
            val openZoomSliderState = openZoomSliderOrNull.value!!
            LaunchedEffect(key1 = zoomData) {
                delay(ZoomSliderTimeoutMs)
                openZoomSliderOrNull.value = null
            }

            ZoomControlSlider(
                modifier = Modifier.padding(horizontal = 10.dp),
                currentZoom = when (openZoomSliderState) {
                    OpenZoomSliderState.FrontCameraZoom -> zoomData.currentFrontCameraZoom
                    OpenZoomSliderState.BackCameraZoom -> zoomData.currentBackCameraZoom
                },
                zoomRange = when (openZoomSliderState) {
                    OpenZoomSliderState.FrontCameraZoom -> zoomData.frontCameraZoomRange
                    OpenZoomSliderState.BackCameraZoom -> zoomData.backCameraZoomRange
                },
                onZoomChange = { newZoom ->
                    onZoomChange(
                        when (openZoomSliderState) {
                            OpenZoomSliderState.FrontCameraZoom -> zoomData.copy(currentFrontCameraZoom = newZoom)
                            OpenZoomSliderState.BackCameraZoom -> zoomData.copy(currentBackCameraZoom = newZoom)
                        }
                    )
                }
            )
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                FlipButton(onClick = onFlipClick)

                ZoomControlOpenButton(
                    zoomData = zoomData,
                    onFrontZoomClick = { openZoomSliderOrNull.value = OpenZoomSliderState.FrontCameraZoom },
                    onBackZoomClick = { openZoomSliderOrNull.value = OpenZoomSliderState.BackCameraZoom },
                    onZoomPresetSelected = { preset, isBack ->
                        if (isBack) {
                            onZoomChange(zoomData.copy(currentBackCameraZoom = preset))
                        } else {
                            onZoomChange(zoomData.copy(currentFrontCameraZoom = preset))
                        }
                    }
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            // 録画中は非表示
            if (!isVideoRecording) {
                CaptureModeSwitch(
                    currentCaptureMode = currentCaptureMode,
                    onChange = onCaptureModeChange
                )
            }

            ShutterButton(
                onClick = onShutterClick,
                isVideoRecording = isVideoRecording
            )

            if (!isVideoRecording) {
                ScreenRotationLockButton(
                    screenRotateType = screenRotateType,
                    onClick = onScreenRotationClick
                )
            }
        }
    }
}

@Composable
private fun Landscape(
    modifier: Modifier = Modifier,
    currentCaptureMode: KomaDroidCameraManager.CaptureMode,
    screenRotateType: ScreenRotateType,
    zoomData: KomaDroidCameraManager.CameraZoomData,
    onCaptureModeChange: (KomaDroidCameraManager.CaptureMode) -> Unit,
    onShutterClick: () -> Unit,
    onFlipClick: () -> Unit,
    onScreenRotationClick: () -> Unit,
    onZoomChange: (KomaDroidCameraManager.CameraZoomData) -> Unit,
    isVideoRecording: Boolean
) {
    val openZoomSliderOrNull = remember { mutableStateOf<OpenZoomSliderState?>(null) }

    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        if (openZoomSliderOrNull.value != null) {
            val openZoomSliderState = openZoomSliderOrNull.value!!
            LaunchedEffect(key1 = zoomData) {
                delay(ZoomSliderTimeoutMs)
                openZoomSliderOrNull.value = null
            }

            ZoomControlSlider(
                modifier = Modifier
                    .weight(1f)
                    .padding(10.dp)
                    .align(Alignment.Bottom),
                currentZoom = when (openZoomSliderState) {
                    OpenZoomSliderState.FrontCameraZoom -> zoomData.currentFrontCameraZoom
                    OpenZoomSliderState.BackCameraZoom -> zoomData.currentBackCameraZoom
                },
                zoomRange = when (openZoomSliderState) {
                    OpenZoomSliderState.FrontCameraZoom -> zoomData.frontCameraZoomRange
                    OpenZoomSliderState.BackCameraZoom -> zoomData.backCameraZoomRange
                },
                onZoomChange = { newZoom ->
                    onZoomChange(
                        when (openZoomSliderState) {
                            OpenZoomSliderState.FrontCameraZoom -> zoomData.copy(currentFrontCameraZoom = newZoom)
                            OpenZoomSliderState.BackCameraZoom -> zoomData.copy(currentBackCameraZoom = newZoom)
                        }
                    )
                }
            )
        } else {
            ZoomControlOpenButton(
                modifier = Modifier.align(Alignment.Bottom),
                zoomData = zoomData,
                onFrontZoomClick = { openZoomSliderOrNull.value = OpenZoomSliderState.FrontCameraZoom },
                onBackZoomClick = { openZoomSliderOrNull.value = OpenZoomSliderState.BackCameraZoom },
                onZoomPresetSelected = { preset, isBack ->
                    if (isBack) {
                        onZoomChange(zoomData.copy(currentBackCameraZoom = preset))
                    } else {
                        onZoomChange(zoomData.copy(currentFrontCameraZoom = preset))
                    }
                }
            )
        }

        Column(
            modifier = Modifier.fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceAround
        ) {
            FlipButton(onClick = onFlipClick)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            if (!isVideoRecording) {
                ScreenRotationLockButton(
                    screenRotateType = screenRotateType,
                    onClick = onScreenRotationClick
                )
            }

            ShutterButton(
                onClick = onShutterClick,
                isVideoRecording = isVideoRecording
            )

            if (!isVideoRecording) {
                CaptureModeSwitch(
                    modifier = Modifier.graphicsLayer { rotationZ = 270f },
                    currentCaptureMode = currentCaptureMode,
                    onChange = onCaptureModeChange
                )
            }
        }
    }
}
