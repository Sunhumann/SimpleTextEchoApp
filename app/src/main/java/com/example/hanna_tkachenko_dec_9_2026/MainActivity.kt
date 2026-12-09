package com.example.hanna_tkachenko_dec_9_2026

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.hanna_tkachenko_dec_9_2026.input.TextEchoScreen
import com.example.hanna_tkachenko_dec_9_2026.ui.theme.Hanna_Tkachenko_Dec_9_2026Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Hanna_Tkachenko_Dec_9_2026Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TextEchoScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
