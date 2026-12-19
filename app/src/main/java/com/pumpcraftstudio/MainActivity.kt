package com.pumpcraftstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.pumpcraftstudio.ui.screens.CompleteProfilePage
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PumpCraftStudioTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CompleteProfilePage("mario.rossi@gmail.com", "Mario", "",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}