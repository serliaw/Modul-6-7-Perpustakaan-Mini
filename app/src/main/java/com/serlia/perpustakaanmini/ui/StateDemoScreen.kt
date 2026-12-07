package com.serlia.perpustakaanmini.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun StateDemoScreen() {

    var nama by rememberSaveable {
        mutableStateOf("")
    }

    var keyword by rememberSaveable {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text("Demo State Pencarian Buku")

        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Peminjam") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = keyword,
            onValueChange = { keyword = it },
            label = { Text("Ketik judul buku") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Kata kunci: $keyword")

        Text("Jumlah karakter: ${keyword.length}")

        Text("Halo $nama, Anda mencari $keyword")

        Button(
            onClick = {
                nama = ""
                keyword = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Reset Semua")
        }
    }
}
