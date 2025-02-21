package com.example.showcaseapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.showcaseapplication.graphql.RickAndMortyService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SearchViewModel : ViewModel() {
    private val apiService = RickAndMortyService().getApolloClient()

    private val _searchQuery = MutableStateFlow("")

    private val _errorMessage = MutableSharedFlow<String>()
    val errorMessage: SharedFlow<String> = _errorMessage

    // TODO: Dodaj query, które pobierze postaci, ich imię i informację o odcinkach, w których występowali
    // przemapuj dane do pojedynczego stringa
    private val allItems: Flow<List<String>> = flowOf()

    val searchResults: StateFlow<List<String>> = allItems.combine(_searchQuery) { items, query ->
        Pair(items, query)
    }
        .map {
            if (it.second.isNotBlank()) it else Pair(emptyList(), it.second)
        }
        .map { (items, query) ->
            items.filter { name -> name.contains(query, ignoreCase = true) }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    fun validateAndSearch(query: String) {
        viewModelScope.launch {
            if (query.isEmpty()) {
                _errorMessage.emit("Search query cannot be empty")
            }
            _searchQuery.value = query
        }
    }

    private fun getEpisodesString(number: Int?): String {
        val episodeLabel = number?.let {
            if (it > 1) {
                "episodes"
            } else {
                "episode"
            }
        }
        return " appeared in $number $episodeLabel"
    }
}
