package com.example.mybrowser.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class BrowserViewModel : ViewModel() {

    // UI State
    data class UiState(
        val url: String? = null,
        val title: String = "",
        val progress: Int = 0,
        val isLoading: Boolean = false,
        val canGoBack: Boolean = false,
        val canGoForward: Boolean = false,
        val error: String? = null
    )

    private val _uiState = MutableStateFlow(UiState())
    val uiState = _uiState.asStateFlow()

    fun onUrlChanged(url: String) {
        _uiState.update { it.copy(url = url, isLoading = true, progress = 0, error = null) }
    }

    fun onProgressChanged(progress: Int) {
        _uiState.update { 
            it.copy(progress = progress, isLoading = progress < 100) 
        }
    }

    fun onPageFinished(url: String) {
        _uiState.update { 
            it.copy(url = url, isLoading = false, progress = 100, error = null) 
        }
    }

    fun onTitleChanged(title: String) {
        _uiState.update { it.copy(title = title) }
    }

    fun onLoadError(error: String) {
        _uiState.update { it.copy(isLoading = false, error = error) }
    }

    // Navigation Commands
    fun goBack(webView: android.webkit.WebView) {
        if (webView.canGoBack()) webView.goBack()
    }

    fun goForward(webView: android.webkit.WebView) {
        if (webView.canGoForward()) webView.goForward()
    }

    fun reload(webView: android.webkit.WebView) {
        webView.reload()
    }

    fun stopLoading(webView: android.webkit.WebView) {
        webView.stopLoading()
    }
}