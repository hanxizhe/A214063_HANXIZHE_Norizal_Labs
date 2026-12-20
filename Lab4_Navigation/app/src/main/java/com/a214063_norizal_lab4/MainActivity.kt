package com.a214063_norizal_lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.a214063_norizal_lab4.ui.theme.LearnLeafTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Lab 4 Task 3: keep the custom Material theme from Lab 3
            LearnLeafTheme {
                LearnLeafApp()
            }
        }
    }
}
