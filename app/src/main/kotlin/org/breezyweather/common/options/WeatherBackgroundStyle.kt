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

package org.breezyweather.common.options

import android.content.Context
import org.breezyweather.R
import org.breezyweather.common.utils.UnitUtils
import org.breezyweather.ui.theme.weatherView.WeatherView

enum class WeatherBackgroundStyle(
    override val id: String,
    val value: Int,
) : BaseEnum {

    RADIAL_GLOW("radial_glow", WeatherView.BACKGROUND_STYLE_RADIAL_GLOW),
    SOLID("solid", WeatherView.BACKGROUND_STYLE_SOLID),
    SHORT_GRADIENT("short_gradient", WeatherView.BACKGROUND_STYLE_SHORT_GRADIENT),
    ;

    companion object {

        fun getInstance(
            value: String,
        ) = entries.firstOrNull {
            it.id == value
        } ?: SOLID
    }

    override val valueArrayId = R.array.weather_background_style_values
    override val nameArrayId = R.array.weather_background_styles

    override fun getName(context: Context) = UnitUtils.getName(context, this)
}
