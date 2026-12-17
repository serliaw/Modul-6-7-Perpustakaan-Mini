package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.serlia.perpustakaanmini.model.OnlineBook

@Composable
fun OnlineBookDetailScreen(
    book: OnlineBook?,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = onBack) {
            Text("Kembali ke Katalog Online")
        }

        if (book == null) {
            Text("Buku tidak ditemukan di hasil pencarian saat ini.")
            Text("Buka Katalog Online dan lakukan pencarian kembali.")
        } else {
            Text(
                "Detail Buku dari API",
                style = MaterialTheme.typography.headlineSmall
            )

            AsyncImage(
                model = book.coverUrl,
                contentDescription = "Sampul ${book.title}",
                placeholder = ColorPainter(Color.LightGray),
                error = ColorPainter(Color.LightGray),
                fallback = ColorPainter(Color.LightGray),
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxWidth().height(230.dp)
            )

            Text("Judul: ${book.title}")
            Text("Penulis: ${book.author}")
            Text("Tahun terbit awal: ${book.publishYear ?: "Tidak diketahui"}")
            Text("Work ID: ${book.workId}")
            Text("Data ini berasal dari server dan tidak disimpan ke Room.")
        }
    }
}
