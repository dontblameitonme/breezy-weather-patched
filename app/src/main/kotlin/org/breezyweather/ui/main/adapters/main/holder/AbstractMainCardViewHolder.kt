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
import android.content.res.ColorStateList
import android.graphics.Color
import android.view.View
import android.view.ViewGroup.MarginLayoutParams
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.CallSuper
import androidx.annotation.ColorInt
import androidx.core.widget.ImageViewCompat
import breezyweather.domain.location.model.Location
import com.google.android.material.card.MaterialCardView
import org.breezyweather.R
import org.breezyweather.common.activities.BreezyActivity
import org.breezyweather.ui.theme.WeatherMonetPalette
import org.breezyweather.ui.theme.resource.providers.ResourceProvider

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
        val palette = WeatherMonetPalette.of(context, location)
        if (itemView is MaterialCardView) {
            (itemView as MaterialCardView).apply {
                elevation = 0f
                cardElevation = 0f
                strokeWidth = 0
                setCardBackgroundColor(palette.surfaceContainer)
            }
        }
        // Keep all standard card header titles/icons harmonized with Monet onSurfaceVariant/onSurface
        itemView.findViewById<TextView>(R.id.title)?.setTextColor(palette.onSurfaceVariant)
        itemView.findViewById<ImageView>(R.id.title_icon)?.let {
            ImageViewCompat.setImageTintList(it, ColorStateList.valueOf(palette.onSurfaceVariant))
        }
        itemView.findViewById<TextView>(R.id.daily_block_title)?.setTextColor(palette.onSurface)
        itemView.findViewById<ImageView>(R.id.daily_block_title_icon)?.let {
            ImageViewCompat.setImageTintList(it, ColorStateList.valueOf(palette.onSurfaceVariant))
        }
        itemView.findViewById<TextView>(R.id.hourly_block_title)?.setTextColor(palette.onSurface)
        itemView.findViewById<ImageView>(R.id.hourly_block_title_icon)?.let {
            ImageViewCompat.setImageTintList(it, ColorStateList.valueOf(palette.onSurfaceVariant))
        }
        itemView.findViewById<TextView>(R.id.nowcasting_block_title)?.setTextColor(palette.onSurface)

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
 * Delegates to Google Material Design 3 `SchemeTonalSpot` Monet palette (`WeatherMonetPalette`).
 */
object WeatherTonalColors {
    @ColorInt
    fun surfaceContainer(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).surfaceContainer

    @ColorInt
    fun surfaceContainerHigh(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).surfaceContainerHigh

    @ColorInt
    fun primaryContainer(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).primaryContainer

    @ColorInt
    fun onPrimaryContainer(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).onPrimaryContainer

    @ColorInt
    fun secondaryContainer(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).secondaryContainer

    @ColorInt
    fun onSecondaryContainer(context: Context, location: Location): Int =
        WeatherMonetPalette.of(context, location).onSecondaryContainer

    @ColorInt
    fun onSurfaceVariant(isLight: Boolean): Int =
        Color.parseColor(if (isLight) "#43474E" else "#C7C5D0")

    @ColorInt
    fun alertContainer(@ColorInt alertColor: Int, isLight: Boolean): Int =
        WeatherMonetPalette.alertColors(alertColor, isLight).first

    @ColorInt
    fun alertAccent(@ColorInt alertColor: Int, isLight: Boolean): Int =
        WeatherMonetPalette.alertColors(alertColor, isLight).second
}
