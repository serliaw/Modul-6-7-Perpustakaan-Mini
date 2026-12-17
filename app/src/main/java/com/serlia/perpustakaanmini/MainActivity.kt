package com.serlia.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.serlia.perpustakaanmini.navigation.LibraryApp
import com.serlia.perpustakaanmini.notifications.LibraryNotifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        LibraryNotifier.createChannel(this)
        setContent {
            LibraryApp()
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    LibraryApp()
}