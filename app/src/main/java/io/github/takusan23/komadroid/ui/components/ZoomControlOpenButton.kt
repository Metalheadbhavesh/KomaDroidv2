package io.github.takusan23.komadroid.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import io.github.takusan23.komadroid.KomaDroidCameraManager
import io.github.takusan23.komadroid.R
import kotlin.math.abs

private val standardPresets = listOf(0.5f, 1.0f, 2.0f, 5.0f)

@Composable
fun ZoomControlOpenButton(
    modifier: Modifier = Modifier,
    zoomData: KomaDroidCameraManager.CameraZoomData,
    onFrontZoomClick: () -> Unit,
    onBackZoomClick: () -> Unit,
    onZoomPresetSelected: (Float, Boolean) -> Unit
) {
    val isRearSelected = remember { mutableStateOf(true) }
    val currentZoom = if (isRearSelected.value) zoomData.currentBackCameraZoom else zoomData.currentFrontCameraZoom
    val zoomRange = if (isRearSelected.value) zoomData.backCameraZoomRange else zoomData.frontCameraZoomRange
    val supportedPresets = standardPresets.filter { zoomRange.contains(it) }

    Surface(
        modifier = modifier,
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = CircleShape
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Camera Switch Toggle Button (Rear vs Front Zoom Control)
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primary,
                onClick = { isRearSelected.value = !isRearSelected.value }
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    text = if (isRearSelected.value) "Rear" else "Front",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            Icon(
                painter = painterResource(id = R.drawable.ic_zoom_in_24),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )

            // Preset chips supported by selected camera range
            supportedPresets.forEach { preset ->
                val isSelected = abs(currentZoom - preset) < 0.1f
                Surface(
                    shape = CircleShape,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                    onClick = { onZoomPresetSelected(preset, isRearSelected.value) }
                ) {
                    Text(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        text = "${preset.formatPreset()}x",
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            // Button to open continuous slider for selected camera
            Surface(
                shape = CircleShape,
                color = Color.Transparent,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                onClick = {
                    if (isRearSelected.value) onBackZoomClick() else onFrontZoomClick()
                }
            ) {
                Text(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    text = "${currentZoom.formatPreset()}x",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

private fun Float.formatPreset(): String {
    return if (this == this.toInt().toFloat()) this.toInt().toString() else "%.1f".format(this)
}
