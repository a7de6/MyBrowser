package com.example.mybrowser.browser

import android.webkit.WebChromeClient
import android.webkit.WebView
import com.example.mybrowser.viewmodel.BrowserViewModel

class BrowserChromeClient(private val viewModel: BrowserViewModel) : WebChromeClient() {

    override fun onProgressChanged(view: WebView, newProgress: Int) {
        super.onProgressChanged(view, newProgress)
        viewModel.onProgressChanged(newProgress)
    }

    override fun onReceivedTitle(view: WebView?, title: String?) {
        super.onReceivedTitle(view, title)
        viewModel.onTitleChanged(title ?: "")
    }

    // Handle Favicon (WebViewCompat handles this better in newer API, but good to have)
    // override fun onReceivedIcon(view: WebView?, icon: Bitmap?) { ... }

    // Handle Permission Requests (Geolocation, Camera, Mic) - Requires AndroidView interop
    // We will handle permissions via Accompanist in Compose layer triggering WebView permission grants.
}