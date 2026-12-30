package com.ujwalmantri.catchacat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ujwalmantri.catchacat.ui.theme.CatchACatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CatchACatTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CatCard(
                        cat = Cat(id = 1, name = "Mochi", locality = "Kothrud"),
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
