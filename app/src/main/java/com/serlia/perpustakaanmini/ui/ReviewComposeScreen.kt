package com.serlia.perpustakaanmini.ui

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun ReviewComposeScreen () {
    val context = LocalContext.current
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Perpustakaan Mini")
        Row {
            Text("Antarmuka: ")
            Text("Jetpack Compose")
        }
        Button(onClick = {
            Toast.makeText(context, "Tombol Compose diklik",
                Toast.LENGTH_SHORT).show()
        }) { Text("Coba Tombol") }

    }
}