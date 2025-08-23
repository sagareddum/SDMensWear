package com.example.sdmenswear.views

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.ui.graphics.Color
import com.example.sdmenswear.ui.theme.SDMensWearTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SDMensWearTheme {
                Scaffold(
                    containerColor = Color.White
                ) { innerPadding ->
                    NavController(
                        innerPadding = innerPadding
                    )
                }
            }
        }
    }
}
