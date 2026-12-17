package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(
    totalBooks: Int,
    totalFavorites: Int,
    onOpenCatalog: () -> Unit,
    onAddBook: () -> Unit,
    onSeedDemo: () -> Unit,
    onTestNotification: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            "Perpustakaan Mini",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Total koleksi: $totalBooks buku")

        Text("Favorit: $totalFavorites buku")

        Button(
            onClick = onOpenCatalog,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lihat Katalog")
        }

        Button(
            onClick = onAddBook,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Tambah Buku")
        }

        if (totalBooks == 0) {

            Button(
                onClick = onSeedDemo,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Muat 6 Buku Contoh")
            }
        }

        Text(
            "Data sekarang disimpan di Room dan tetap ada setelah aplikasi ditutup."
        )

        Button(
            onClick = onTestNotification,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Uji Notifikasi Lokal")
        }
    }
}
