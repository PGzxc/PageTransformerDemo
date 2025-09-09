package com.pgzxc.pagetransformer.factory

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import com.pgzxc.pagetransformer.type.PageAnimationType
import kotlin.math.abs
import kotlin.math.max

object PageTransformerFactory {

    fun create(type: PageAnimationType): ViewPager2.PageTransformer {
        return when (type) {
            PageAnimationType.DEPTH -> DepthPageTransformer()
            PageAnimationType.ZOOM_OUT -> ZoomOutPageTransformer()
            PageAnimationType.ROTATE -> RotatePageTransformer()
        }
    }

    // 1、深度翻页
    private class DepthPageTransformer : ViewPager2.PageTransformer {
        override fun transformPage(page: View, position: Float) {
            page.apply {
                when {
                    position < -1 -> alpha = 0f
                    position <= 0 -> {
                        alpha = 1f
                        translationX = 0f
                        scaleX = 1f
                        scaleY = 1f
                    }
                    position <= 1 -> {
                        alpha = 1 - position
                        translationX = page.width * -position
                        val scaleFactor = 0.75f + (1 - 0.75f) * (1 - abs(position))
                        scaleX = scaleFactor
                        scaleY = scaleFactor
                    }
                    else -> alpha = 0f
                }
            }
        }
    }

    // 2、卡片缩放
    private class ZoomOutPageTransformer : ViewPager2.PageTransformer {
        private val minScale = 0.85f
        private val minAlpha = 0.5f

        override fun transformPage(page: View, position: Float) {
            page.apply {
                when {
                    position < -1 -> alpha = 0f
                    position <= 1 -> {
                        val scaleFactor = max(minScale, 1 - abs(position))
                        val vertMargin = height * (1 - scaleFactor) / 2
                        val horzMargin = width * (1 - scaleFactor) / 2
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

    //3、立体翻转
    private class RotatePageTransformer : ViewPager2.PageTransformer {
        override fun transformPage(page: View, position: Float) {
            page.apply {
                pivotX = if (position < 0f) width.toFloat() else 0f
                pivotY = height * 0.5f
                rotationY = 90f * position
                alpha = if (abs(position) <= 0.5f) 1f else 0f
            }
        }
    }
}
