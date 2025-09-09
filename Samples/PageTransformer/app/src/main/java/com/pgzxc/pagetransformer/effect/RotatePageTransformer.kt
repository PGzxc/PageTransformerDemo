package com.pgzxc.pagetransformer.effect

import android.view.View
import androidx.viewpager2.widget.ViewPager2
import kotlin.math.abs


//立体翻转（RotatePageTransformer）
class RotatePageTransformer : ViewPager2.PageTransformer {
    override fun transformPage(page: View, position: Float) {
        page.apply {
            pivotX = if (position < 0f) width.toFloat() else 0f
            pivotY = height * 0.5f
            rotationY = 90f * position
            alpha = if (abs(position) <= 0.5f) 1f else 0f
        }
    }
}
