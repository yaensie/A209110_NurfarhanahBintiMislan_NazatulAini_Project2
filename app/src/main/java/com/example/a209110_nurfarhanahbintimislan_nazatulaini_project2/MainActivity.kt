package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.ui.theme.A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            A209110_NurfarhanahBintiMislan_NazatulAini_Project2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FeelioApp()
                }
            }
        }
    }
}