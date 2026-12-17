package com.serlia.perpustakaanmini.data.remote

import com.serlia.perpustakaanmini.model.OnlineBook
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RemoteCatalogRepository(private val api: OpenLibraryApi) {

    suspend fun search(query: String): List<OnlineBook> {
        return api.searchBooks(query).docs.orEmpty().mapNotNull { dto ->
            val key = dto.key?.takeIf {
                it.startsWith("/works/")
            } ?: return@mapNotNull null

            val title = dto.title?.trim()?.takeIf(String::isNotBlank)
                ?: return@mapNotNull null

            OnlineBook(
                workId = key.substringAfterLast('/'),
                title = title,
                author = dto.authorNames?.firstOrNull().orEmpty()
                    .ifBlank { "Penulis tidak diketahui" },
                publishYear = dto.firstPublishYear,
                coverId = dto.coverId
            )
        }.distinctBy { it.workId }
    }

    companion object {
        fun create(): RemoteCatalogRepository {
            val retrofit = Retrofit.Builder()
                .baseUrl("https://openlibrary.org/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            return RemoteCatalogRepository(
                retrofit.create(OpenLibraryApi::class.java)
            )
        }
    }
}


