
package com.serlia.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.serlia.perpustakaanmini.data.remote.RemoteCatalogRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

class OnlineCatalogViewModel(
    private val repository: RemoteCatalogRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnlineCatalogUiState())
    val uiState: StateFlow<OnlineCatalogUiState> = _uiState.asStateFlow()
    private var searchJob: Job? = null

    fun updateQuery(query: String) {
        _uiState.update { it.copy(query = query) }
    }

    fun searchBooks() {
        val query = _uiState.value.query.trim()
        searchJob?.cancel()

        if (query.isBlank()) {
            _uiState.update {
                it.copy(
                    books = emptyList(),
                    isLoading = false,
                    errorMessage = "Masukkan kata kunci pencarian"
                )
            }
            return
        }

        searchJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    books = emptyList(),
                    isLoading = true,
                    errorMessage = null,
                    hasSearched = true
                )
            }

            try {
                val books = repository.search(query)
                _uiState.update {
                    it.copy(
                        books = books,
                        isLoading = false,
                        hasSearched = true
                    )
                }
            } catch (cancel: CancellationException) {
                throw cancel
            } catch (e: IOException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Koneksi gagal. Periksa internet lalu coba lagi."
                    )
                }
            } catch (e: HttpException) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Server mengembalikan HTTP ${e.code()}."
                    )
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Gagal membaca data API: ${e.message ?: "error"}"
                    )
                }
            }
        }
    }
}
