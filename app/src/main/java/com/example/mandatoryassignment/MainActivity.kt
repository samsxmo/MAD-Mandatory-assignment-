package com.example.mandatoryassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mandatoryassignment.ui.navigation.AppNavGraph
import com.example.mandatoryassignment.ui.theme.MandatoryAssignmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MandatoryAssignmentTheme {
                AppNavGraph()
            }
        }
    }
}




