package com.serlia.perpustakaanmini.model

data class OnlineBook(
    val workId: String,
    val title: String,
    val author: String,
    val publishYear: Int?,
    val coverId: Long?
) {
    val coverUrl: String?
        get() = coverId?.let {
            "https://covers.openlibrary.org/b/id/$it-M.jpg"
        }
}

