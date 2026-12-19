package com.example.mybrowser

import android.os.Bundle
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.webkit.WebViewCompat
import com.example.mybrowser.browser.BrowserChromeClient
import com.example.mybrowser.browser.BrowserWebViewClient
import com.example.mybrowser.browser.WebViewFactory
import com.example.mybrowser.ui.theme.Theme
import com.example.mybrowser.viewmodel.BrowserViewModel

class MainActivity : ComponentActivity() {

    private val viewModel: BrowserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Theme {
                BrowserScreen(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun BrowserScreen(viewModel: BrowserViewModel) {
    val context = LocalContext.current
    var webView by remember { mutableStateOf<WebView?>(null) }

    // Create WebView once via AndroidView factory
    AndroidView(
        factory = { ctx ->
            WebViewFactory.createWebView(ctx, viewModel).also { wv ->
                webView = wv
                // Load initial URL
                wv.loadUrl(viewModel.uiState.value.url ?: "https://duckduckgo.com")
            }
        },
        update = { wv ->
            // Update logic if needed (e.g., URL changes from VM)
        },
        modifier = Modifier.fillMaxSize()
    )
}