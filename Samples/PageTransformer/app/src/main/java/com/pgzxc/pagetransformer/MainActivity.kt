package com.pgzxc.pagetransformer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.pgzxc.pagetransformer.effect.DepthPageTransformer
import com.pgzxc.pagetransformer.factory.PageTransformerFactory
import com.pgzxc.pagetransformer.type.PageAnimationType

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager2 = findViewById<ViewPager2>(R.id.viewPager2)
        val items = listOf("Page 1", "Page 2", "Page 3", "Page 4")
        viewPager2.adapter = MyAdapter(items)

        // 设置翻页动画
        //viewPager2.setPageTransformer(DepthPageTransformer())

        // 一键切换不同翻页动画
        viewPager2.setPageTransformer(PageTransformerFactory.create(PageAnimationType.ROTATE))
    }
}
