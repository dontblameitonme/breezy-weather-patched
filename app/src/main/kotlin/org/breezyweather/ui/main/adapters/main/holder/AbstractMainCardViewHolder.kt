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
import org.breezyweather.ui.theme.ThemeManager
import org.breezyweather.ui.theme.resource.providers.ResourceProvider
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
            (itemView as MaterialCardView).apply {
                elevation = 0f
                cardElevation = 0f
                strokeWidth = 0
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
 */
object WeatherTonalColors {
    @ColorInt
    private fun skySeed(context: Context, location: Location): Int {
        val delegate = ThemeManager.getInstance(context).weatherThemeDelegate
        return delegate.getBackgroundColor(
            context,
            WeatherViewController.getWeatherKind(location),
            WeatherViewController.isDaylight(location)
        )
    }

    @ColorInt
    private fun normalizeSeed(@ColorInt color: Int, maxValue: Float, maxSat: Float): Int {
        val hsv = FloatArray(3)
        Color.colorToHSV(color, hsv)
        hsv[1] = hsv[1].coerceAtMost(maxSat)
        hsv[2] = hsv[2].coerceAtMost(maxValue)
        return Color.HSVToColor(hsv)
    }

    @ColorInt
    fun surfaceContainer(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        val raw = skySeed(context, location)
        if (raw == Color.TRANSPARENT) {
            return Color.parseColor(if (isLight) "#F5E4DA" else "#231E1C")
        }
        return if (isLight) {
            val seed = normalizeSeed(raw, maxValue = 0.92f, maxSat = 0.45f)
            ColorUtils.blendARGB(Color.WHITE, seed, 0.12f)
        } else {
            val seed = normalizeSeed(raw, maxValue = 0.58f, maxSat = 0.65f)
            ColorUtils.blendARGB(Color.parseColor("#1B1918"), seed, 0.28f)
        }
    }

    @ColorInt
    fun surfaceContainerHigh(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        val raw = skySeed(context, location)
        if (raw == Color.TRANSPARENT) {
            return Color.parseColor(if (isLight) "#EED9CE" else "#312B28")
        }
        return if (isLight) {
            val seed = normalizeSeed(raw, maxValue = 0.88f, maxSat = 0.48f)
            ColorUtils.blendARGB(Color.parseColor("#F5F0EC"), seed, 0.20f)
        } else {
            val seed = normalizeSeed(raw, maxValue = 0.65f, maxSat = 0.62f)
            ColorUtils.blendARGB(Color.parseColor("#282422"), seed, 0.34f)
        }
    }

    @ColorInt
    fun primaryContainer(context: Context, location: Location): Int {
        val isLight = ThemeManager.isLightTheme(context, location)
        val raw = skySeed(context, location)
        if (raw == Color.TRANSPARENT) {
            return Color.parseColor(if (isLight) "#FFDBC9" else "#753405")
        }
        val hsv = FloatArray(3)
        Color.colorToHSV(raw, hsv)
        if (isLight) {
            hsv[1] = hsv[1].coerceAtLeast(0.24f).coerceAtMost(0.45f)
            hsv[2] = 0.98f
        } else {
            hsv[1] = hsv[1].coerceAtLeast(0.35f).coerceAtMost(0.75f)
            hsv[2] = 0.46f
        }
        return Color.HSVToColor(hsv)
    }

    @ColorInt
    fun onPrimaryContainer(context: Context, location: Location): Int {
        val bg = primaryContainer(context, location)
        return if (ColorUtils.calculateLuminance(bg) > 0.42) {
            Color.parseColor("#231712")
        } else {
            Color.parseColor("#FFF4EE")
        }
    }

    @ColorInt
    fun onSurfaceVariant(isLight: Boolean): Int {
        return Color.parseColor(if (isLight) "#52443C" else "#D7C2B7")
    }

    @ColorInt
    fun alertContainer(@ColorInt alertColor: Int, isLight: Boolean): Int {
        return if (isLight) {
            val seed = normalizeSeed(alertColor, maxValue = 0.85f, maxSat = 0.65f)
            ColorUtils.blendARGB(Color.WHITE, seed, 0.16f)
        } else {
            val seed = normalizeSeed(alertColor, maxValue = 0.68f, maxSat = 0.72f)
            ColorUtils.blendARGB(Color.parseColor("#191A1E"), seed, 0.30f)
        }
    }

    @ColorInt
    fun alertAccent(@ColorInt alertColor: Int, isLight: Boolean): Int {
        val hsv = FloatArray(3)
        Color.colorToHSV(alertColor, hsv)
        if (isLight) {
            hsv[1] = hsv[1].coerceAtMost(0.82f)
            hsv[2] = hsv[2].coerceAtMost(0.62f)
        } else {
            hsv[1] = hsv[1].coerceAtMost(0.55f)
            hsv[2] = hsv[2].coerceAtLeast(0.88f)
        }
        return Color.HSVToColor(hsv)
    }
}
