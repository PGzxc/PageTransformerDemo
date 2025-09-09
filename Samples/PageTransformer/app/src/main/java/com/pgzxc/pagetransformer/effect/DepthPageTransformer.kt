package com.pgzxc.pagetransformer.effect

import android.view.View
import androidx.viewpager2.widget.ViewPager2

//深度翻页（DepthPageTransformer）
class DepthPageTransformer : ViewPager2.PageTransformer {
    override fun transformPage(page: View, position: Float) {
        page.apply {
            when {
                position < -1 -> { // 屏幕左侧不可见
                    alpha = 0f
                }
                position <= 0 -> { // 向左滑动的当前页
                    alpha = 1f
                    translationX = 0f
                    scaleX = 1f
                    scaleY = 1f
                }
                position <= 1 -> { // 向右滑动的下一页
                    alpha = 1 - position
                    translationX = page.width * -position
                    val scaleFactor = 0.75f + (1 - 0.75f) * (1 - Math.abs(position))
                    scaleX = scaleFactor
                    scaleY = scaleFactor
                }
                else -> { // 屏幕右侧不可见
                    alpha = 0f
                }
            }
        }
    }
}
