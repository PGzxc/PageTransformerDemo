package com.pgzxc.pagecurldemo.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import eu.wewox.pagecurl.ExperimentalPageCurlApi
import eu.wewox.pagecurl.page.PageCurl
import eu.wewox.pagecurl.page.rememberPageCurlState
import kotlinx.coroutines.launch

//控制翻页+ 按钮驱动（上一页/下一页）
@OptIn(ExperimentalPageCurlApi::class)
@Composable
fun CurlWithControls() {
    val state = rememberPageCurlState()
    val scope = rememberCoroutineScope()
    val pages = (1..10).map { "Page $it" }

    Column {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { scope.launch { state.prev()}}) { Text("Prev") }
            Button(onClick = { scope.launch { state.next() } }) { Text("Next") }
        }

        PageCurl(count = pages.size, state = state, modifier = Modifier.background(MaterialTheme.colorScheme.primary)) { i ->
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(pages[i], style = MaterialTheme.typography.bodyLarge)
            }
        }
    }
}
