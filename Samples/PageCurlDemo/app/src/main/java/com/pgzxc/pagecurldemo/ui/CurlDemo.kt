package com.pgzxc.pagecurldemo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.page.PageCurl

@OptIn(ExperimentalPageCurlApi::class)
@Composable
@Preview()
fun CurlDemo() {
    val pages = listOf("One", "Two", "Three")
    PageCurl(count = pages.size) { index ->
        Box(
            modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.primary),
            contentAlignment = Alignment.Center
        ) {
            Text(text = pages[index], style = MaterialTheme.typography.bodyLarge)
        }
    }
}
