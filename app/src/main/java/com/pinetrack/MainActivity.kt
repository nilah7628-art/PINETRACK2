package com.pinetrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.pinetrack.navigation.PineTrackAppNavGraph
import com.pinetrack.ui.theme.PineTrackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PineTrackTheme {
                PineTrackAppNavGraph()
            }
        }
    }
}
