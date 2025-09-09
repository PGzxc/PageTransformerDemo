package com.pgzxc.pagecurldemo.ui

import android.content.res.Resources
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import coil.compose.AsyncImage
import com.pgzxc.pagecurldemo.R
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.page.PageCurl

@OptIn(ExperimentalPageCurlApi::class)
@Composable
@Preview()
fun CurlImageNet() {

    val urls = listOf(
        "https://img0.baidu.com/it/u=3611088670,2458896382&fm=253&fmt=auto&app=120&f=JPEG?w=500&h=1083",
        "https://img1.baidu.com/it/u=3677381888,3027116986&fm=253&fmt=auto&app=138&f=JPEG?w=500&h=758",
        "https://img0.baidu.com/it/u=106239714,1643905876&fm=253&fmt=auto&app=138&f=JPEG?w=304&h=404"

        )

    PageCurl(count = urls.size) { i ->
        AsyncImage(
            model = urls[i],
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }


}