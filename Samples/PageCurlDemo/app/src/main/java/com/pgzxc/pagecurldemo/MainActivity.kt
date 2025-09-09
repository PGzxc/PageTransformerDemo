package com.pgzxc.pagecurldemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.pgzxc.pagecurldemo.ui.CurlDemo
import com.pgzxc.pagecurldemo.ui.CurlImageLocal
import com.pgzxc.pagecurldemo.ui.CurlImageNet
import com.pgzxc.pagecurldemo.ui.CurlWithControls

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CurlImageNet()
        }
    }
}
