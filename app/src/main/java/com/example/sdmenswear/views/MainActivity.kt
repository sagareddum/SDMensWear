package com.example.sdmenswear.views

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Scaffold
import androidx.compose.ui.graphics.Color
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.example.sdmenswear.ui.theme.SDMensWearTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true

        setContent {
            SDMensWearTheme {
                Scaffold(
                    containerColor = Color.White
                ) { innerPadding ->
                    ShopScreen(
                        innerPadding = innerPadding,
                        totalShops = 5,
                        totalEmployees = 28,
                        attendanceToday = "92%",
                        pendingSalaries = "₹45,000",
                        onTakeAttendanceClick = { /* Preview */ },
                        onAddEmployeeClick= { /* Preview */ },
                        onAddAdvancePaymentClick= { /* Preview */ },
                        onViewSalaryReportsClick= { /* Preview */ }
                    )
                }
            }
        }
    }
}
