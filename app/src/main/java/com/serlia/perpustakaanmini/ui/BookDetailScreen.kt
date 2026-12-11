package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import com.serlia.perpustakaanmini.model.Book

@Composable
fun BookDetailScreen(
    book: Book?,
    isFavorite: Boolean,
    onBack: () -> Unit,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {

    var confirmDelete by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Button(
            onClick = onBack
        ) {
            Text("Kembali")
        }

        if (book == null) {

            Text("Buku tidak ditemukan")

        } else {

            Text(
                "Detail Buku",
                style = MaterialTheme.typography.headlineSmall
            )

            Text("ID: ${book.id}")

            Text("Judul: ${book.title}")

            Text("Penulis: ${book.author}")

            Text("Kategori: ${book.category}")

            Text("Stok: ${book.stock}")

            Button(
                onClick = {
                    onEdit(book.id)
                }
            ) {
                Text("Ubah Buku")
            }

            Button(
                onClick = {
                    onToggleFavorite(book.id)
                }
            ) {
                Text(
                    if (isFavorite)
                        "Hapus Favorit"
                    else
                        "Tambah Favorit"
                )
            }

            Button(
                onClick = {
                    confirmDelete = true
                }
            ) {
                Text("Hapus Buku")
            }

            if (confirmDelete) {

                AlertDialog(

                    onDismissRequest = {
                        confirmDelete = false
                    },

                    title = {
                        Text("Konfirmasi Hapus")
                    },

                    text = {
                        Text("Hapus buku '${book.title}'?")
                    },

                    confirmButton = {

                        TextButton(
                            onClick = {
                                confirmDelete = false
                                onDelete(book.id)
                            }
                        ) {
                            Text("Hapus")
                        }
                    },

                    dismissButton = {

                        TextButton(
                            onClick = {
                                confirmDelete = false
                            }
                        ) {
                            Text("Batal")
                        }
                    }
                )
            }
        }
    }
}
