package com.example.mybrowser

import android.net.Uri

data class SearchEngine(
    val id: String,
    val name: String,
    val searchUrl: String,
    val homeUrl: String
)

object SearchEngines {

    val all: List<SearchEngine> = listOf(
        SearchEngine("duckduckgo", "DuckDuckGo", "https://duckduckgo.com/?q=", "https://duckduckgo.com"),
        SearchEngine("google", "Google", "https://www.google.com/search?q=", "https://www.google.com"),
        SearchEngine("brave", "Brave Search", "https://search.brave.com/search?q=", "https://search.brave.com"),
        SearchEngine("bing", "Bing", "https://www.bing.com/search?q=", "https://www.bing.com"),
        SearchEngine("ecosia", "Ecosia", "https://www.ecosia.org/search?q=", "https://www.ecosia.org")
    )

    fun byId(id: String): SearchEngine = all.firstOrNull { it.id == id } ?: all.first()

    // Turns what the user typed into a full web address, or a search.
    fun resolveInput(input: String, engine: SearchEngine): String? {
        val text = input.trim()
        if (text.isEmpty()) return null
        val lower = text.lowercase()
        if (lower.startsWith("http://") || lower.startsWith("https://")) return text
        val looksLikeAddress = !text.contains(" ") && (text.contains(".") || lower.startsWith("localhost"))
        return if (looksLikeAddress) "https://$text" else engine.searchUrl + Uri.encode(text)
    }
}
