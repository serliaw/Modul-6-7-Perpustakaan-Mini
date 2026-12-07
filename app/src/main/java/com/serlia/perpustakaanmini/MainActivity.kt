package com.serlia.perpustakaanmini

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.serlia.perpustakaanmini.ui.StateDemoScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StateDemoScreen()
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    MaterialTheme {
        StateDemoScreen()
    }
}