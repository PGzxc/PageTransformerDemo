package com.pgzxc.pagecurldemo.ui

import android.content.res.Resources
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.pgzxc.pagecurldemo.R
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.page.PageCurl

@OptIn(ExperimentalPageCurlApi::class)
@Composable
@Preview()
fun CurlImageLocal() {

    val pics = listOf(
        R.drawable.ic_launcher,
        R.drawable.ic_launcher_background,
        R.drawable.ic_launcher_foreground,

        )

    PageCurl(count = pics.size) { i ->
        Image(
            painter = painterResource(pics[i]),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }

}