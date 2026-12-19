package com.example.mybrowser.browser

import android.net.Uri
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewClientCompat
import com.example.mybrowser.viewmodel.BrowserViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class BrowserWebViewClient(private val viewModel: BrowserViewModel) : WebViewClientCompat() {

    override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
        val url = request.url.toString()
        val scheme = request.url.scheme

        // Handle external intents (tel:, mailto:, intent://, market://)
        if (scheme != "http" && scheme != "https" && scheme != "file") {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val intent = android.content.Intent(android.content.Intent.ACTION_VIEW, Uri.parse(url))
                    intent.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK)
                    view.context.startActivity(intent)
                } catch (e: Exception) {
                    // Ignore unhandled schemes
                }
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
        
        // Inject CSS for "Reader Mode" or custom styling if needed later
    }

    override fun onReceivedError(view: WebView, request: WebResourceRequest, error: android.webkit.WebResourceError) {
        super.onReceivedError(view, request, error)
        if (request.isForMainFrame) {
            viewModel.onLoadError(error.description.toString())
        }
    }
}