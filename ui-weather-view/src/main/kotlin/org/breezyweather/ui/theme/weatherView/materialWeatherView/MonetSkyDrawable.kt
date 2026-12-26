/*
 * This file is part of Breezy Weather.
 *
 * Breezy Weather is free software: you can redistribute it and/or modify it
 * under the terms of the GNU Lesser General Public License as published by the
 * Free Software Foundation, version 3 of the License.
 *
 * Breezy Weather is distributed in the hope that it will be useful, but
 * WITHOUT ANY WARRANTY; without even the implied warranty of MERCHANTABILITY
 * or FITNESS FOR A PARTICULAR PURPOSE. See the GNU Lesser General Public
 * License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Breezy Weather. If not, see <https://www.gnu.org/licenses/>.
 */

package org.breezyweather.ui.theme.weatherView.materialWeatherView

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.ColorFilter
import android.graphics.LinearGradient
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.PixelFormat
import android.graphics.RadialGradient
import android.graphics.Shader
import android.graphics.drawable.Drawable
import androidx.annotation.ColorInt
import androidx.core.graphics.ColorUtils
import org.breezyweather.ui.theme.weatherView.WeatherView
import kotlin.math.max

/**
 * Draws the 3 Material Design 3 weather sky backdrop styles with dithering enabled
 * to avoid 8-bit OLED banding while leaving native WeatherImplementor animations intact.
 */
class MonetSkyDrawable(
    @WeatherView.BackgroundStyleRule private val style: Int,
    @ColorInt private val surfaceColor: Int,
    @ColorInt private val skyTopColor: Int,
    @ColorInt private val skyMidColor: Int,
    private val isLight: Boolean,
) : Drawable() {

    private val glowPaint = Paint(Paint.ANTI_ALIAS_FLAG or Paint.DITHER_FLAG)
    private var cachedWidth = -1
    private var cachedHeight = -1

    override fun draw(canvas: Canvas) {
        val b = bounds
        val w = b.width()
        val h = b.height()
        if (w <= 0 || h <= 0) return

        canvas.drawColor(surfaceColor)
        if (style == WeatherView.BACKGROUND_STYLE_SOLID) return

        if (cachedWidth != w || cachedHeight != h || glowPaint.shader == null) {
            cachedWidth = w
            cachedHeight = h
            glowPaint.shader = when (style) {
                WeatherView.BACKGROUND_STYLE_RADIAL_GLOW -> {
                    val glowSeed = if (isLight) skyMidColor else ColorUtils.blendARGB(skyMidColor, skyTopColor, 0.25f)
                    val radius = max(w * 0.62f, 1f)
                    val sy = (h * 0.34f) / radius
                    val cx = w * 0.5f
                    val cy = h * 0.06f
                    val matrix = Matrix().apply {
                        setScale(1f, sy, cx, cy)
                    }
                    RadialGradient(
                        cx,
                        cy,
                        radius,
                        intArrayOf(
                            ColorUtils.setAlphaComponent(glowSeed, if (isLight) 66 else 92),
                            ColorUtils.setAlphaComponent(glowSeed, if (isLight) 28 else 40),
                            ColorUtils.setAlphaComponent(surfaceColor, 0)
                        ),
                        floatArrayOf(0f, 0.46f, 1f),
                        Shader.TileMode.CLAMP
                    ).apply {
                        setLocalMatrix(matrix)
                    }
                }
                else -> { // BACKGROUND_STYLE_SHORT_GRADIENT
                    val topColor = if (isLight) {
                        ColorUtils.blendARGB(surfaceColor, skyMidColor, 0.46f)
                    } else {
                        ColorUtils.blendARGB(surfaceColor, ColorUtils.blendARGB(skyTopColor, skyMidColor, 0.55f), 0.72f)
                    }
                    LinearGradient(
                        0f,
                        0f,
                        0f,
                        h * 0.36f,
                        intArrayOf(
                            topColor,
                            ColorUtils.blendARGB(surfaceColor, topColor, 0.68f),
                            ColorUtils.blendARGB(surfaceColor, topColor, 0.34f),
                            ColorUtils.blendARGB(surfaceColor, topColor, 0.11f),
                            surfaceColor
                        ),
                        floatArrayOf(0f, 0.30f, 0.58f, 0.80f, 1f),
                        Shader.TileMode.CLAMP
                    )
                }
            }
        }
        canvas.drawRect(b, glowPaint)
    }

    override fun setAlpha(alpha: Int) {
        glowPaint.alpha = alpha
        invalidateSelf()
    }

    override fun setColorFilter(colorFilter: ColorFilter?) {
        glowPaint.colorFilter = colorFilter
        invalidateSelf()
    }

    @Deprecated("Deprecated in Java")
    override fun getOpacity(): Int = PixelFormat.OPAQUE

    companion object {
        fun safeFallbackColor(@ColorInt color: Int): Boolean = color != Color.TRANSPARENT
    }
}
