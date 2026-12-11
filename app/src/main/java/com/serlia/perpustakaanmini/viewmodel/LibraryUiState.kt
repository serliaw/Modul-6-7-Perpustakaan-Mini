package com.serlia.perpustakaanmini.viewmodel

import com.serlia.perpustakaanmini.model.Book

data class LibraryUiState(

    val books: List<Book> = emptyList(),

    val searchQuery: String = "",

    val favoriteIds: Set<String> = emptySet(),

    val isLoading: Boolean = true

) {

    val visibleBooks: List<Book>
        get() = books.filter {

            it.title.contains(
                searchQuery,
                ignoreCase = true
            ) ||
                    it.author.contains(
                        searchQuery,
                        ignoreCase = true
                    )
        }

    val favoriteBooks: List<Book>
        get() = books.filter {
            it.id in favoriteIds
        }
}
