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

package org.breezyweather.ui.main.adapters.main.holder

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import android.view.View
import android.view.ViewGroup.MarginLayoutParams
import androidx.annotation.CallSuper
import androidx.annotation.ColorInt
import androidx.core.graphics.ColorUtils
import breezyweather.domain.location.model.Location
import com.google.android.material.card.MaterialCardView
import org.breezyweather.R
import org.breezyweather.common.activities.BreezyActivity
import org.breezyweather.common.extensions.dpToPx
import org.breezyweather.ui.theme.ThemeManager
import org.breezyweather.ui.theme.resource.providers.ResourceProvider
import org.breezyweather.ui.theme.weatherView.WeatherView
import org.breezyweather.ui.theme.weatherView.WeatherViewController

@SuppressLint("ObjectAnimatorBinding")
abstract class AbstractMainCardViewHolder(
    view: View,
) : AbstractMainViewHolder(view) {
    protected var mLocation: Location? = null

    @CallSuper
    open fun onBindView(
        activity: BreezyActivity,
        location: Location,
        provider: ResourceProvider,
        listAnimationEnabled: Boolean,
        itemAnimationEnabled: Boolean,
    ) {
        super.onBindView(activity, location, provider, listAnimationEnabled, itemAnimationEnabled)
        mLocation = location
        if (itemView is MaterialCardView) {
            val isLight = ThemeManager.isLightTheme(context, location)
            (itemView as MaterialCardView).apply {
                elevation = 0f
                cardElevation = 0f
                strokeWidth = context.dpToPx(0.75f).toInt().coerceAtLeast(1)
                strokeColor = if (isLight) {
                    ColorUtils.setAlphaComponent(Color.BLACK, 14)
                } else {
                    ColorUtils.setAlphaComponent(Color.WHITE, 22)
                }
                setCardBackgroundColor(WeatherTonalColors.surfaceContainer(context, location))
            }
        }
        val params = itemView.layoutParams as MarginLayoutParams
        val horizontalMargin = context.resources.getDimensionPixelSize(R.dimen.normal_margin)
        val verticalMargin = context.resources.getDimensionPixelSize(R.dimen.small_margin) / 2
        params.setMargins(
            horizontalMargin / 2,
            verticalMargin + context.resources.getDimensionPixelSize(R.dimen.small_margin) / 4,
            horizontalMargin / 2,
            verticalMargin + context.resources.getDimensionPixelSize(R.dimen.small_margin) / 4
        )
        itemView.layoutParams = params
    }

    @CallSuper
    open fun onBindView(
        activity: BreezyActivity,
        location: Location,
        provider: ResourceProvider,
        listAnimationEnabled: Boolean,
        itemAnimationEnabled: Boolean,
        selectedTab: String?,
        setSelectedTab: (String?) -> Unit,
    ) {
        onBindView(activity, location, provider, listAnimationEnabled, itemAnimationEnabled)
    }

    @SuppressLint("MissingSuperCall")
    override fun onBindView(
        context: Context,
        location: Location,
        provider: ResourceProvider,
        listAnimationEnabled: Boolean,
        itemAnimationEnabled: Boolean,
    ) {
        throw RuntimeException("Deprecated method.")
    }
}

/**
 * Computes weather-harmonized Material Design 3 tonal surface colors matching DESIGN.md.
 * Uses translucent atmospheric tones over the live WeatherView sky so cards never collapse
 * into dead black boxes against bright blue night or warm sunny backgrounds.
 */
object WeatherTonalColors {
    @ColorInt
    private fun skySeed(context: Context, location: Location): Int {
        val kind = WeatherViewController.getWeatherKind(location)
        val isDay = WeatherViewController.isDaylight(location)
        // MeteorShowerImplementor.themeColor is very dark (#141C2C) while the rendered sky
        // gradient is rich cobalt-indigo (#364277). Match the actual visible sky tone.
        if (kind == WeatherView.WEATHER_KIND_CLEAR && !isDay) {
            return Color.rgb(54, 66, 119)
        }
        val delegate = ThemeManager.getInstance(context).weatherThemeDelegate
        return delegate.getBackgroundColor(context, kind, isDay)
    }

    @ColorInt
    private fun normalizeSeed(
        @ColorInt color: Int,
        minValue: Float = 0f,
        maxValue: Float = 1f,
        maxSat: Float = 1f,
    ): Int {
        val hsv = FloatArray(3)
        Color.colorToHSV(color, hsv)
        hsv[1] = hsv[1].coerceAtMost(maxSat)
        hsv[2] = hsv[2].coerceIn(minValue, maxValue)
        return Color.HSVToColor(hsv)
    }

    @ColorInt
    fun surfaceContainer(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        val raw = skySeed(context, location)
        if (raw == Color.TRANSPARENT) {
            return ColorUtils.setAlphaComponent(
                Color.parseColor(if (isLight) "#F7F2EE" else "#202430"),
                if (isLight) 232 else 208
            )
        }
        val base = if (isLight) {
            val seed = normalizeSeed(raw, minValue = 0.85f, maxValue = 0.96f, maxSat = 0.35f)
            ColorUtils.blendARGB(Color.WHITE, seed, 0.22f)
        } else {
            val seed = normalizeSeed(raw, minValue = 0.30f, maxValue = 0.44f, maxSat = 0.50f)
            ColorUtils.blendARGB(Color.parseColor("#111624"), seed, 0.58f)
        }
        return ColorUtils.setAlphaComponent(base, if (isLight) 232 else 204)
    }

    @ColorInt
    fun surfaceContainerHigh(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        return if (isLight) {
            ColorUtils.setAlphaComponent(Color.BLACK, 16)
        } else {
            ColorUtils.setAlphaComponent(Color.WHITE, 28)
        }
    }

    @ColorInt
    fun primaryContainer(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        val raw = skySeed(context, location)
        if (raw == Color.TRANSPARENT) {
            return Color.parseColor(if (isLight) "#D8E2FF" else "#B4C8FF")
        }
        val hsv = FloatArray(3)
        Color.colorToHSV(raw, hsv)
        if (isLight) {
            hsv[1] = hsv[1].coerceIn(0.22f, 0.40f)
            hsv[2] = 0.94f
        } else {
            // Luminous pastel M3 primary container stands out cleanly on dark tonal cards
            hsv[1] = hsv[1].coerceIn(0.26f, 0.38f)
            hsv[2] = 0.93f
        }
        return Color.HSVToColor(hsv)
    }

    @ColorInt
    fun onPrimaryContainer(context: Context, location: Location): Int {
        val bg = primaryContainer(context, location)
        return if (ColorUtils.calculateLuminance(bg) > 0.36) {
            val hsv = FloatArray(3)
            Color.colorToHSV(bg, hsv)
            hsv[1] = (hsv[1] + 0.30f).coerceAtMost(0.75f)
            hsv[2] = 0.22f
            Color.HSVToColor(hsv)
        } else {
            Color.parseColor("#FFFFFF")
        }
    }

    @ColorInt
    fun onSurfaceVariant(isLight: Boolean): Int {
        return Color.parseColor(if (isLight) "#44474E" else "#E2E6F2")
    }

    @ColorInt
    fun alertContainer(@ColorInt alertColor: Int, isLight: Boolean): Int {
        val base = if (isLight) {
            val seed = normalizeSeed(alertColor, minValue = 0.72f, maxValue = 0.90f, maxSat = 0.55f)
            ColorUtils.blendARGB(Color.WHITE, seed, 0.22f)
        } else {
            val seed = normalizeSeed(alertColor, minValue = 0.38f, maxValue = 0.56f, maxSat = 0.58f)
            ColorUtils.blendARGB(Color.parseColor("#131826"), seed, 0.52f)
        }
        return ColorUtils.setAlphaComponent(base, if (isLight) 232 else 212)
    }

    @ColorInt
    fun alertAccent(@ColorInt alertColor: Int, isLight: Boolean): Int {
        val hsv = FloatArray(3)
        Color.colorToHSV(alertColor, hsv)
        if (isLight) {
            hsv[1] = hsv[1].coerceAtMost(0.80f)
            hsv[2] = hsv[2].coerceAtMost(0.58f)
        } else {
            hsv[1] = hsv[1].coerceAtMost(0.50f)
            hsv[2] = hsv[2].coerceAtLeast(0.92f)
        }
        return Color.HSVToColor(hsv)
    }
}
