package com.sharmadhiraj.appundermaintenancedemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.sharmadhiraj.appundermaintenancedemo.maintenance.MaintenanceGate
import com.sharmadhiraj.appundermaintenancedemo.ui.AppTheme
import com.sharmadhiraj.appundermaintenancedemo.ui.HomeScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                MaintenanceGate {
                    HomeScreen()
                }
            }
        }
    }
}
