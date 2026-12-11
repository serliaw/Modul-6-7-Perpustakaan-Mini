package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.serlia.perpustakaanmini.model.Book

@Composable
fun BookListScreen(
    books: List<Book>,
    searchQuery: String,
    favoriteIds: Set<String>,
    onlyAvailable: Boolean,
    onOnlyAvailableChange: (Boolean) -> Unit,
    onQueryChange: (String) -> Unit,
    onBookClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text(
            "Katalog Buku",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onQueryChange,
            label = {
                Text("Cari judul atau penulis")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        // Filter hanya buku yang tersedia
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = onlyAvailable,
                onCheckedChange = onOnlyAvailableChange
            )

            Text("Hanya tersedia")
        }

        Text("${books.size} buku ditemukan")

        if (books.isEmpty()) {

            Text("Tidak ada buku yang sesuai pencarian.")

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    items = books,
                    key = { it.id }
                ) { book ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            Text(
                                book.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                "${book.author} • ${book.category} • stok: ${book.stock}"
                            )

                            Button(
                                onClick = {
                                    onBookClick(book.id)
                                }
                            ) {
                                Text("Lihat Detail")
                            }

                            Button(
                                onClick = {
                                    onToggleFavorite(book.id)
                                }
                            ) {
                                Text(
                                    if (book.id in favoriteIds)
                                        "Hapus Favorit"
                                    else
                                        "Tambah Favorit"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
