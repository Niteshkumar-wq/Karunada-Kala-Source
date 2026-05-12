package com.karunadakala.source

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.karunadakala.source.ui.theme.KarunadaKalaTheme
import com.karunadakala.source.ui.navigation.KarunadaKalaNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KarunadaKalaTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    KarunadaKalaNavHost()
                }
            }
        }
    }
}
