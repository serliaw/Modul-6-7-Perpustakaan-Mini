package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.serlia.perpustakaanmini.model.Book

@Composable
fun FavoritesScreen(
    favoriteBooks: List<Book>,
    onBookClick: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text("Buku Favorit")

        if (favoriteBooks.isEmpty()) {

            Text(
                "Belum ada buku favorit. Tambahkan dari Katalog."
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                items(
                    favoriteBooks,
                    key = { it.id }
                ) { book ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {

                            Text(book.title)

                            Text("Penulis: ${book.author}")

                            Button(
                                onClick = {
                                    onBookClick(book.id)
                                }
                            ) {
                                Text("Detail")
                            }

                            Button(
                                onClick = {
                                    onRemoveFavorite(book.id)
                                }
                            ) {
                                Text("Hapus dari Favorit")
                            }
                        }
                    }
                }
            }
        }
    }
}
