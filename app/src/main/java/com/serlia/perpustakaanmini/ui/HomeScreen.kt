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
    onOpenFavorites: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {

        Text(
            "Perpustakaan Mini",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Total koleksi: $totalBooks buku")

        Text("Buku favorit: $totalFavorites")

        Button(
            onClick = onOpenCatalog,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka Katalog")
        }

        Button(
            onClick = onOpenFavorites,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lihat Favorit")
        }

        Text("Data Modul 4 belum tersimpan secara permanen.")
    }
}
