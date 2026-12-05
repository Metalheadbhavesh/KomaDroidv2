package io.github.takusan23.komadroid.tool

import android.opengl.Matrix
import androidx.compose.ui.geometry.Rect

/**
 * Shared geometry helper ensuring OpenGL rendering (via AkariCore MVP matrices)
 * and Compose interaction overlay share the exact same coordinate transformation
 * and boundary calculations for the floating secondary camera window.
 */
object CameraGeometryHelper {

    /**
     * Applies the shared OpenGL transformation matrix matching drawFrame():
     * - rotateM() when landscape.
     * - translateM(xPos, yPos, 1f).
     * - scaleM(scale, scale).
     */
    fun applyPopupTransformation(
        matrix: FloatArray,
        scale: Float,
        xPos: Float,
        yPos: Float,
        isLandscape: Boolean
    ) {
        if (isLandscape) {
            Matrix.rotateM(matrix, 0, 90f, 0f, 0f, 1f)
        }
        Matrix.translateM(matrix, 0, xPos, yPos, 1f)
        Matrix.scaleM(matrix, 0, scale, scale, 1f)
    }

    /**
     * Calculates the bounding rectangle of the floating popup camera window in Compose pixels
     * using the exact coordinate transformation convention for portrait and landscape.
     */
    fun calculateFloatingWindowRect(
        containerWidth: Float,
        containerHeight: Float,
        scale: Float,
        xPos: Float,
        yPos: Float,
        isLandscape: Boolean
    ): Rect {
        val width = containerWidth * scale
        val height = containerHeight * scale

        val centerX: Float
        val centerY: Float

        if (isLandscape) {
            // Landscape with positive 90-degree Z rotation:
            // centerX = W/2 - yPos * W/2
            // centerY = H/2 - xPos * H/2
            centerX = containerWidth / 2f - (yPos * (containerWidth / 2f))
            centerY = containerHeight / 2f - (xPos * (containerHeight / 2f))
        } else {
            // Portrait:
            // centerX = W/2 + xPos * W/2
            // centerY = H/2 - yPos * H/2
            centerX = containerWidth / 2f + (xPos * (containerWidth / 2f))
            centerY = containerHeight / 2f + (-yPos * (containerHeight / 2f))
        }

        val left = centerX - (width / 2f)
        val top = centerY - (height / 2f)

        return Rect(left = left, top = top, right = left + width, bottom = top + height)
    }

    /**
     * Clamps translation values so the complete floating window stays within the OpenGL NDC viewport [-1, 1].
     */
    fun clampPosition(xPos: Float, yPos: Float, scale: Float): Pair<Float, Float> {
        val maxPos = (1.0f - scale).coerceAtLeast(0.0f)
        val minPos = -maxPos
        return Pair(
            xPos.coerceIn(minPos, maxPos),
            yPos.coerceIn(minPos, maxPos)
        )
    }
}
