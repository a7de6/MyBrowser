package com.example.mybrowser.browser

import android.content.Intent
import android.net.Uri
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.mybrowser.viewmodel.BrowserViewModel

class BrowserWebViewClient(private val viewModel: BrowserViewModel) : WebViewClient() {

    override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
        val url = request.url.toString()
        val scheme = request.url.scheme

        // Handle external intents (tel:, mailto:, intent://, market://)
        if (scheme != "http" && scheme != "https" && scheme != "file") {
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                view.context.startActivity(intent)
            } catch (e: Exception) {
                // Ignore unhandled schemes
            }
            return true
        }

        // Update ViewModel URL state
        viewModel.onUrlChanged(url)
        return false // Allow WebView to load
    }

    override fun onPageFinished(view: WebView, url: String) {
        super.onPageFinished(view, url)
        viewModel.onPageFinished(url)
    }

    override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
        super.onReceivedError(view, request, error)
        if (request.isForMainFrame) {
            viewModel.onLoadError(error.description.toString())
        }
    }
}
