package com.pgzxc.pagetransformer.effect

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs
import kotlin.math.max

//卡片缩放（ZoomOutPageTransformer）
class ZoomOutPageTransformer : ViewPager2.PageTransformer {
    private val minScale = 0.85f
    private val minAlpha = 0.5f

    override fun transformPage(page: View, position: Float) {
        page.apply {
            when {
                position < -1 -> alpha = 0f
                position <= 1 -> {
                    val scaleFactor = max(minScale, 1 - abs(position))
                    val vertMargin = page.height * (1 - scaleFactor) / 2
                    val horzMargin = page.width * (1 - scaleFactor) / 2
                    translationX = if (position < 0) horzMargin - vertMargin / 2
                    else -horzMargin + vertMargin / 2

                    scaleX = scaleFactor
                    scaleY = scaleFactor
                    alpha = minAlpha + (scaleFactor - minScale) / (1 - minScale) * (1 - minAlpha)
                }
                else -> alpha = 0f
            }
        }
    }
}
