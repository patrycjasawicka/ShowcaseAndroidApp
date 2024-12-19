package com.example.showcaseapplication

import androidx.lifecycle.ViewModel

class SearchViewModel : ViewModel() {
    // TODO: Zmodyfikuj przykład w taki sposób, żeby wykorzystać StateFlow i SharedFlow
    private var _searchQuery = ""
    private var _searchResults = emptyList<String>()
    val searchResults = _searchResults

    private var _errorMessage = ""
    val errorMessage = _errorMessage

    private val allItems = listOf("Apple", "Banana", "Cherry", "Date", "Elderberry", "Fig", "Grape")

    init {
        _searchQuery
            .let { query ->
                if (query.isNotBlank()) {
                    val results = allItems.filter { it.contains(query, ignoreCase = true) }
                    _searchResults = results
                } else {
                    _searchResults = emptyList()
                }
            }
    }

    fun validateAndSearch(query: String) {
        if (query.isEmpty()) {
            _errorMessage = "Search query cannot be empty"
        }
        _searchQuery = query
    }
}
