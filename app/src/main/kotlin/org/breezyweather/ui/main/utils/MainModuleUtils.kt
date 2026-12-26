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

package org.breezyweather.ui.main.utils

import android.animation.Animator
import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.view.View
import androidx.interpolator.view.animation.FastOutSlowInInterpolator
import org.breezyweather.common.extensions.dpToPx

object MainModuleUtils {

    private const val BASE_ENTER_DURATION: Long = 260

    fun getEnterAnimator(view: View, pendingCount: Int): Animator {
        val offsetY = view.context.dpToPx(16f)
        return AnimatorSet().apply {
            playTogether(
                ObjectAnimator.ofFloat(view, "alpha", 0f, 1f),
                ObjectAnimator.ofFloat(view, "translationY", offsetY, 0f)
            )
            interpolator = FastOutSlowInInterpolator()
            duration = BASE_ENTER_DURATION
            startDelay = (pendingCount * 35L).coerceAtMost(140L)
        }
    }
}
