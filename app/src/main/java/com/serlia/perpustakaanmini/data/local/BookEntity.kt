package com.serlia.perpustakaanmini.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.serlia.perpustakaanmini.model.Book

@Entity(tableName = "books")
data class BookEntity(

    @PrimaryKey
    val id: String,

    val title: String,

    val author: String,

    val category: String,

    val stock: Int,

    val isFavorite: Boolean = false

)

fun BookEntity.toBook() =
    Book(
        id = id,
        title = title,
        author = author,
        category = category,
        stock = stock
    )

fun Book.toEntity(isFavorite: Boolean = false) =
    BookEntity(
        id = id,
        title = title,
        author = author,
        category = category,
        stock = stock,
        isFavorite = isFavorite
    )
