package com.example.mybrowser.browser

import android.content.Context
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebSettings
import android.webkit.WebView
import androidx.webkit.WebViewCompat
import com.example.mybrowser.viewmodel.BrowserViewModel

object WebViewFactory {

    fun createWebView(context: Context, viewModel: BrowserViewModel): WebView {
        val webView = WebView(context).apply {
            // Enable System WebView features (WebViewCompat)
            WebViewCompat.setWebContentsDebuggingEnabled(true)

            settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                databaseEnabled = true
                cacheMode = WebSettings.LOAD_DEFAULT
                mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW // Security
                allowFileAccess = false // Security
                allowContentAccess = false // Security
                allowFileAccessFromFileURLs = false // Security
                allowUniversalAccessFromFileURLs = false // Security
                mediaPlaybackRequiresUserGesture = false
                loadWithOverviewMode = true
                useWideViewPort = true
                builtInZoomControls = true
                displayZoomControls = false
                supportZoom = true
                // User Agent
                userAgentString = "Mozilla/5.0 (Linux; Android 10; MyBrowser) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36"
            }

            // Clients
            webViewClient = BrowserWebViewClient(viewModel)
            webChromeClient = BrowserChromeClient(viewModel)

            // Cookie Manager
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, false)
        }
        return webView
    }
}