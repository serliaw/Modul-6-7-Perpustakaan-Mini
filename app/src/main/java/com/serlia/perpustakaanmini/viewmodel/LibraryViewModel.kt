package com.serlia.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import com.serlia.perpustakaanmini.data.BookRepository
import com.serlia.perpustakaanmini.data.local.toBook
import com.serlia.perpustakaanmini.model.Book

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LibraryViewModel(
    private val repository: BookRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(LibraryUiState())

    val uiState: StateFlow<LibraryUiState> =
        _uiState.asStateFlow()

    init {
        viewModelScope.launch {

            repository.books.collect { entities ->

                _uiState.update { previous ->

                    previous.copy(

                        books = entities.map {
                            it.toBook()
                        },

                        favoriteIds = entities
                            .filter { it.isFavorite }
                            .map { it.id }
                            .toSet(),

                        isLoading = false
                    )
                }
            }
        }
    }

    fun updateSearchQuery(query: String) {

        _uiState.update {
            it.copy(searchQuery = query)
        }
    }

    fun saveBook(book: Book) {

        viewModelScope.launch {
            repository.save(book)
        }
    }

    fun deleteBook(id: String) {

        viewModelScope.launch {
            repository.delete(id)
        }
    }

    fun toggleFavorite(id: String) {

        viewModelScope.launch {
            repository.toggleFavorite(id)
        }
    }

    fun loadDemoBooks() {

        viewModelScope.launch {
            repository.seedDemoBooks()
        }
    }
}
