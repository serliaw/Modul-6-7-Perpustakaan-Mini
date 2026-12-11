package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

import com.serlia.perpustakaanmini.model.Book

import java.util.UUID

@Composable
fun BookFormScreen(
    book: Book?,
    onSave: (Book) -> Unit,
    onCancel: () -> Unit
) {

    var title by rememberSaveable(book?.id) {
        mutableStateOf(book?.title ?: "")
    }

    var author by rememberSaveable(book?.id) {
        mutableStateOf(book?.author ?: "")
    }

    var category by rememberSaveable(book?.id) {
        mutableStateOf(book?.category ?: "")
    }

    var stockText by rememberSaveable(book?.id) {
        mutableStateOf(book?.stock?.toString() ?: "")
    }

    var error by rememberSaveable(book?.id) {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),

        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {

        Text(
            if (book == null) "Tambah Buku" else "Ubah Buku",
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Judul buku") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = author,
            onValueChange = { author = it },
            label = { Text("Penulis") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Kategori") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = stockText,
            onValueChange = { stockText = it },
            label = { Text("Stok (bilangan bulat >= 0)") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        if (error.isNotEmpty()) {
            Text(
                error,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {

                val number = stockText.toIntOrNull()

                error = when {
                    title.isBlank() ->
                        "Judul wajib diisi"

                    author.isBlank() ->
                        "Penulis wajib diisi"

                    category.isBlank() ->
                        "Kategori wajib diisi"

                    number == null || number < 0 ->
                        "Stok harus bilangan bulat >= 0"

                    else -> ""
                }

                if (error.isEmpty()) {

                    onSave(
                        Book(
                            id = book?.id
                                ?: UUID.randomUUID().toString(),

                            title = title.trim(),
                            author = author.trim(),
                            category = category.trim(),
                            stock = number!!
                        )
                    )
                }
            }
        ) {
            Text("Simpan")
        }

        Button(
            onClick = onCancel
        ) {
            Text("Batal")
        }
    }
}
