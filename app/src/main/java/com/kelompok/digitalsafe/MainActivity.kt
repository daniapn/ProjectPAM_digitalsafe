package com.kelompok.digitalsafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.kelompok.digitalsafe.ui.navigation.DigitalSafeApp
import com.kelompok.digitalsafe.ui.theme.ProjectPAM_digitalsafeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ProjectPAM_digitalsafeTheme{
                DigitalSafeApp()
            }
        }
    }
}
