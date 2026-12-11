package com.serlia.perpustakaanmini.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

import com.serlia.perpustakaanmini.data.BookRepository

class LibraryViewModelFactory(
    private val repository: BookRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        require(
            modelClass.isAssignableFrom(
                LibraryViewModel::class.java
            )
        )

        return LibraryViewModel(repository) as T
    }
}
