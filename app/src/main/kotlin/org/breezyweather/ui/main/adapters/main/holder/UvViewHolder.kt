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

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.content.res.AppCompatResources
import com.google.android.material.progressindicator.LinearProgressIndicator
import breezyweather.domain.location.model.Location
import org.breezyweather.R
import org.breezyweather.common.activities.BreezyActivity
import org.breezyweather.common.extensions.currentLocale
import org.breezyweather.common.options.appearance.DetailScreen
import org.breezyweather.common.utils.helpers.IntentHelper
import org.breezyweather.domain.weather.model.getContentDescription
import org.breezyweather.domain.weather.model.getLevel
import org.breezyweather.domain.weather.model.getShape
import org.breezyweather.domain.weather.model.getUVColor
import org.breezyweather.ui.theme.WeatherMonetPalette
import org.breezyweather.ui.theme.resource.providers.ResourceProvider
import org.breezyweather.unit.formatting.format
import kotlin.math.roundToInt

class UvViewHolder(parent: ViewGroup) : AbstractMainCardViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.container_main_uv, parent, false)
) {
    private val sunShapeView: ImageView = itemView.findViewById(R.id.sun_shape)
    private val uvIndexValueView: TextView = itemView.findViewById(R.id.uv_index_value)
    private val uvIndexLevelView: TextView = itemView.findViewById(R.id.uv_index_level)
    private val uvProgress: LinearProgressIndicator = itemView.findViewById(R.id.uv_progress)

    override fun onBindView(
        activity: BreezyActivity,
        location: Location,
        provider: ResourceProvider,
        listAnimationEnabled: Boolean,
        itemAnimationEnabled: Boolean,
    ) {
        super.onBindView(activity, location, provider, listAnimationEnabled, itemAnimationEnabled)

        val palette = WeatherMonetPalette.of(context, location)
        uvIndexValueView.setTextColor(palette.onSurface)
        uvIndexLevelView.setTextColor(palette.onSurfaceVariant)

        val talkBackBuilder = StringBuilder(context.getString(R.string.uv_index))
        val uv = location.weather!!.current?.uV
        sunShapeView.setImageDrawable(
            AppCompatResources.getDrawable(
                context,
                uv?.getShape() ?: R.drawable.uv_unknown
            )
        )
        val uvIndex = uv?.index?.roundToInt()
        uvIndexValueView.text = uvIndex?.format(decimals = 0, locale = context.currentLocale) ?: "-"
        uvIndexLevelView.text = uv?.getLevel(context) ?: "-"
        uvProgress.apply {
            max = 11
            progress = (uvIndex ?: 0).coerceIn(0, 11)
            trackColor = palette.surfaceContainerHighest
            val indicatorColor = if (uv != null && (uvIndex ?: 0) > 0) {
                uv.getUVColor(context)
            } else {
                palette.primary
            }
            setIndicatorColor(indicatorColor)
        }

        location.weather!!.current?.uV?.getContentDescription(context)?.let {
            talkBackBuilder.append(context.getString(R.string.colon_separator))
            talkBackBuilder.append(it)
        }

        itemView.contentDescription = talkBackBuilder.toString()
        itemView.setOnClickListener {
            IntentHelper.startDailyWeatherActivity(
                context as BreezyActivity,
                location.formattedId,
                location.weather!!.todayIndex,
                DetailScreen.TAG_UV_INDEX
            )
        }
    }
}
