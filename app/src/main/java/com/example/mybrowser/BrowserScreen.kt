package com.example.mybrowser

import android.app.Activity
import android.webkit.WebView
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.mybrowser.browser.WebViewFactory
import com.example.mybrowser.data.SettingsRepository
import com.example.mybrowser.viewmodel.BrowserViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

@Composable
fun BrowserScreen(viewModel: BrowserViewModel) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val scope = rememberCoroutineScope()

    val settings = remember { SettingsRepository(context.applicationContext) }
    val engineId by settings.searchEngine.collectAsState(initial = "duckduckgo")
    val engine = SearchEngines.byId(engineId)
    val ui by viewModel.uiState.collectAsState()

    var webView by remember { mutableStateOf<WebView?>(null) }
    var urlText by remember { mutableStateOf("") }
    var showSettings by remember { mutableStateOf(false) }

    // Load the start page (or the page we were on) once the WebView exists
    LaunchedEffect(webView) {
        val wv = webView ?: return@LaunchedEffect
        val savedId = settings.searchEngine.first()
        val startUrl = viewModel.uiState.value.url ?: SearchEngines.byId(savedId).homeUrl
        wv.loadUrl(startUrl)
    }

    // Keep the address bar in sync with the page
    LaunchedEffect(ui.url) {
        urlText = ui.url ?: ""
    }

    // Back button goes back in the page first, then closes the app
    BackHandler {
        val wv = webView
        if (wv != null && wv.canGoBack()) {
            wv.goBack()
        } else {
            (context as? Activity)?.finish()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Address bar
        OutlinedTextField(
            value = urlText,
            onValueChange = { urlText = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            singleLine = true,
            shape = RoundedCornerShape(28.dp),
            placeholder = { Text("Search or enter address") },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Go,
                keyboardType = KeyboardType.Uri
            ),
            keyboardActions = KeyboardActions(
                onGo = {
                    val target = SearchEngines.resolveInput(urlText, engine)
                    if (target != null) {
                        webView?.loadUrl(target)
                        focusManager.clearFocus()
                    }
                }
            )
        )

        // Loading bar
        if (ui.isLoading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        } else {
            Spacer(modifier = Modifier.height(4.dp))
        }

        // The web page
        AndroidView(
            factory = { ctx ->
                WebViewFactory.createWebView(ctx, viewModel).also { webView = it }
            },
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        )

        // Bottom navigation bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { webView?.let { viewModel.goBack(it) } }) {
                Text("←", fontSize = 22.sp)
            }
            IconButton(onClick = { webView?.let { viewModel.goForward(it) } }) {
                Text("→", fontSize = 22.sp)
            }
            IconButton(onClick = {
                webView?.let {
                    if (ui.isLoading) viewModel.stopLoading(it) else viewModel.reload(it)
                }
            }) {
                Text(if (ui.isLoading) "✕" else "↻", fontSize = 22.sp)
            }
            IconButton(onClick = { webView?.loadUrl(engine.homeUrl) }) {
                Text("⌂", fontSize = 22.sp)
            }
            IconButton(onClick = { showSettings = true }) {
                Text("⋮", fontSize = 22.sp)
            }
        }
    }

    if (showSettings) {
        SearchEngineDialog(
            selectedId = engine.id,
            onSelect = { id -> scope.launch { settings.setSearchEngine(id) } },
            onDismiss = { showSettings = false }
        )
    }
}
