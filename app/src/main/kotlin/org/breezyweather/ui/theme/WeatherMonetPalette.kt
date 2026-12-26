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

package org.breezyweather.ui.theme

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Color
import androidx.annotation.ColorInt
import androidx.core.graphics.ColorUtils
import breezyweather.domain.location.model.Location
import com.google.android.material.color.utilities.DynamicScheme
import com.google.android.material.color.utilities.Hct
import com.google.android.material.color.utilities.MaterialDynamicColors
import com.google.android.material.color.utilities.SchemeTonalSpot
import org.breezyweather.ui.theme.weatherView.WeatherView
import org.breezyweather.ui.theme.weatherView.WeatherViewController

/**
 * Generates official Google Material Design 3 Monet tonal palettes (`SchemeTonalSpot`)
 * for all 12 weather kinds × daylight × light/dark mode using the actual rendered
 * `weather_background_*.xml` gradient colors as seeds.
 */
@SuppressLint("RestrictedApi")
object WeatherMonetPalette {

    data class Palette(
        @ColorInt val seed: Int,
        @ColorInt val skyTop: Int,
        @ColorInt val skyMid: Int,
        @ColorInt val surface: Int,
        @ColorInt val surfaceContainerLow: Int,
        @ColorInt val surfaceContainer: Int,
        @ColorInt val surfaceContainerHigh: Int,
        @ColorInt val surfaceContainerHighest: Int,
        @ColorInt val onSurface: Int,
        @ColorInt val onSurfaceVariant: Int,
        @ColorInt val outline: Int,
        @ColorInt val outlineVariant: Int,
        @ColorInt val primary: Int,
        @ColorInt val onPrimary: Int,
        @ColorInt val primaryContainer: Int,
        @ColorInt val onPrimaryContainer: Int,
        @ColorInt val secondary: Int,
        @ColorInt val secondaryContainer: Int,
        @ColorInt val onSecondaryContainer: Int,
        @ColorInt val tertiary: Int,
        @ColorInt val tertiaryContainer: Int,
        @ColorInt val onTertiaryContainer: Int,
        val isLight: Boolean,
    ) {
        /** Subtle scroll indicator overlay that blends cleanly into [surfaceContainer]. */
        @get:ColorInt
        val trendScrollHighlight: Int
            get() = ColorUtils.setAlphaComponent(onSurface, if (isLight) 14 else 14)

        /** Low-contrast horizontal center line inside trend charts. */
        @get:ColorInt
        val chartDivider: Int
            get() = ColorUtils.setAlphaComponent(outlineVariant, if (isLight) 180 else 150)

        /** Crisp secondary accent curve color (low temperature / alternate series). */
        @get:ColorInt
        val trendLowLine: Int
            get() = tertiary
    }

    private data class CacheKey(
        val weatherKind: Int,
        val daylight: Boolean,
        val isLight: Boolean,
    )

    private val mdc = MaterialDynamicColors()
    private val cache = mutableMapOf<CacheKey, Palette>()
    private val alertCache = mutableMapOf<Pair<Int, Boolean>, Pair<Int, Int>>()

    /**
     * Exact top/mid gradient stops matching `ui-weather-view/src/main/res/drawable*\/weather_background_*.xml`.
     */
    private fun skyStops(
        @WeatherView.WeatherKindRule weatherKind: Int,
        daylight: Boolean,
        isLight: Boolean,
    ): Pair<Int, Int> {
        return if (isLight) {
            when (weatherKind) {
                WeatherView.WEATHER_KIND_CLEAR -> if (daylight) {
                    Color.rgb(0xFF, 0xBA, 0x5E) to Color.rgb(0xE6, 0x95, 0x35)
                } else {
                    Color.rgb(0x17, 0x1D, 0x52) to Color.rgb(0x3F, 0x4D, 0xBA)
                }
                WeatherView.WEATHER_KIND_CLOUD -> Color.rgb(0x64, 0xDB, 0xFF) to Color.rgb(0x47, 0x8C, 0xB8)
                WeatherView.WEATHER_KIND_CLOUDY -> Color.rgb(0xAF, 0xBC, 0xC7) to Color.rgb(0x5E, 0x73, 0x85)
                WeatherView.WEATHER_KIND_FOG -> Color.rgb(0xA2, 0xC3, 0xFF) to Color.rgb(0x65, 0x7C, 0xA8)
                WeatherView.WEATHER_KIND_HAIL -> Color.rgb(0xA0, 0xAF, 0xC1) to Color.rgb(0x5B, 0x75, 0x91)
                WeatherView.WEATHER_KIND_HAZE -> Color.rgb(0xFF, 0xDD, 0xA1) to Color.rgb(0xB5, 0x8B, 0x4F)
                WeatherView.WEATHER_KIND_RAINY -> Color.rgb(0x97, 0xB6, 0xD1) to Color.rgb(0x42, 0x6E, 0x96)
                WeatherView.WEATHER_KIND_SLEET -> Color.rgb(0xB4, 0xD3, 0xED) to Color.rgb(0x4D, 0x77, 0xA8)
                WeatherView.WEATHER_KIND_SNOW -> Color.rgb(0x93, 0xA2, 0xAD) to Color.rgb(0x58, 0x73, 0x8C)
                WeatherView.WEATHER_KIND_THUNDER,
                WeatherView.WEATHER_KIND_THUNDERSTORM,
                -> Color.rgb(0xAB, 0x90, 0xDB) to Color.rgb(0x6C, 0x52, 0x99)
                WeatherView.WEATHER_KIND_WIND -> Color.rgb(0x96, 0xD0, 0xA3) to Color.rgb(0x3D, 0x8C, 0x62)
                else -> Color.rgb(0x2B, 0x6C, 0xB0) to Color.rgb(0x2B, 0x6C, 0xB0)
            }
        } else {
            when (weatherKind) {
                WeatherView.WEATHER_KIND_CLEAR -> if (daylight) {
                    Color.rgb(0x59, 0x2B, 0x19) to Color.rgb(0xCC, 0x61, 0x43)
                } else {
                    Color.rgb(0x17, 0x1D, 0x52) to Color.rgb(0x3F, 0x4D, 0xBA)
                }
                WeatherView.WEATHER_KIND_CLOUD -> Color.rgb(0x1C, 0x2F, 0x75) to Color.rgb(0x58, 0x5D, 0x6D)
                WeatherView.WEATHER_KIND_CLOUDY -> Color.rgb(0x23, 0x26, 0x2C) to Color.rgb(0x52, 0x5D, 0x66)
                WeatherView.WEATHER_KIND_FOG -> Color.rgb(0x13, 0x1B, 0x45) to Color.rgb(0x2A, 0x54, 0x76)
                WeatherView.WEATHER_KIND_HAIL -> Color.rgb(0x33, 0x5A, 0x7E) to Color.rgb(0x43, 0x5A, 0x6F)
                WeatherView.WEATHER_KIND_HAZE -> Color.rgb(0x4D, 0x33, 0x14) to Color.rgb(0x75, 0x51, 0x25)
                WeatherView.WEATHER_KIND_RAINY -> Color.rgb(0x23, 0x33, 0x61) to Color.rgb(0x2F, 0x49, 0x97)
                WeatherView.WEATHER_KIND_SLEET -> Color.rgb(0x23, 0x30, 0x6B) to Color.rgb(0x35, 0x49, 0xA4)
                WeatherView.WEATHER_KIND_SNOW -> Color.rgb(0x35, 0x3A, 0x47) to Color.rgb(0x45, 0x57, 0x62)
                WeatherView.WEATHER_KIND_THUNDER,
                WeatherView.WEATHER_KIND_THUNDERSTORM,
                -> Color.rgb(0x2F, 0x2B, 0x38) to Color.rgb(0x50, 0x40, 0x6D)
                WeatherView.WEATHER_KIND_WIND -> Color.rgb(0x31, 0x3E, 0x3A) to Color.rgb(0x52, 0x9B, 0x73)
                else -> Color.rgb(0x2B, 0x6C, 0xB0) to Color.rgb(0x3F, 0x4D, 0xBA)
            }
        }
    }

    fun of(context: Context, location: Location?): Palette {
        val weatherKind = WeatherViewController.getWeatherKind(location)
        val daylight = WeatherViewController.isDaylight(location)
        val isLight = ThemeManager.isLightTheme(context, location)
        return of(weatherKind, daylight, isLight)
    }

    fun of(
        @WeatherView.WeatherKindRule weatherKind: Int,
        daylight: Boolean,
        isLight: Boolean,
    ): Palette {
        val key = CacheKey(weatherKind, daylight, isLight)
        return synchronized(cache) {
            cache.getOrPut(key) {
                val (top, mid) = skyStops(weatherKind, daylight, isLight)
                val scheme: DynamicScheme = SchemeTonalSpot(Hct.fromInt(mid), !isLight, 0.0)
                Palette(
                    seed = mid,
                    skyTop = top,
                    skyMid = mid,
                    surface = mdc.surface().getArgb(scheme),
                    surfaceContainerLow = mdc.surfaceContainerLow().getArgb(scheme),
                    surfaceContainer = mdc.surfaceContainer().getArgb(scheme),
                    surfaceContainerHigh = mdc.surfaceContainerHigh().getArgb(scheme),
                    surfaceContainerHighest = mdc.surfaceContainerHighest().getArgb(scheme),
                    onSurface = mdc.onSurface().getArgb(scheme),
                    onSurfaceVariant = mdc.onSurfaceVariant().getArgb(scheme),
                    outline = mdc.outline().getArgb(scheme),
                    outlineVariant = mdc.outlineVariant().getArgb(scheme),
                    primary = mdc.primary().getArgb(scheme),
                    onPrimary = mdc.onPrimary().getArgb(scheme),
                    primaryContainer = mdc.primaryContainer().getArgb(scheme),
                    onPrimaryContainer = mdc.onPrimaryContainer().getArgb(scheme),
                    secondary = mdc.secondary().getArgb(scheme),
                    secondaryContainer = mdc.secondaryContainer().getArgb(scheme),
                    onSecondaryContainer = mdc.onSecondaryContainer().getArgb(scheme),
                    tertiary = mdc.tertiary().getArgb(scheme),
                    tertiaryContainer = mdc.tertiaryContainer().getArgb(scheme),
                    onTertiaryContainer = mdc.onTertiaryContainer().getArgb(scheme),
                    isLight = isLight
                )
            }
        }
    }

    /**
     * Generates a calm, WCAG-compliant M3 container + accent pair from an alert severity color.
     */
    fun alertColors(@ColorInt alertColor: Int, isLight: Boolean): Pair<Int, Int> {
        val key = alertColor to isLight
        return synchronized(alertCache) {
            alertCache.getOrPut(key) {
                val scheme = SchemeTonalSpot(Hct.fromInt(alertColor), !isLight, 0.0)
                val container = if (isLight) {
                    mdc.primaryContainer().getArgb(scheme)
                } else {
                    mdc.surfaceContainerHigh().getArgb(scheme).let { base ->
                        ColorUtils.blendARGB(base, mdc.primaryContainer().getArgb(scheme), 0.35f)
                    }
                }
                val accent = if (isLight) {
                    mdc.primary().getArgb(scheme)
                } else {
                    mdc.primary().getArgb(scheme)
                }
                container to accent
            }
        }
    }

    @ColorInt
    fun alertOnContainer(@ColorInt alertColor: Int, isLight: Boolean): Int {
        val scheme = SchemeTonalSpot(Hct.fromInt(alertColor), !isLight, 0.0)
        return if (isLight) {
            mdc.onPrimaryContainer().getArgb(scheme)
        } else {
            mdc.onSurface().getArgb(scheme)
        }
    }
}
