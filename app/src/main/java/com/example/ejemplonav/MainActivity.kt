package com.example.ejemplonav

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ejemplonav.navigation.AppNavigation
import com.example.ejemplonav.ui.theme.EjemploNavTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjemploNavTheme {
                AppNavigation()
            }
        }
    }
}
