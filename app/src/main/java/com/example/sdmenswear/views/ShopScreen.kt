package com.example.sdmenswear.views

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sdmenswear.components.AppActionCard
import com.example.sdmenswear.components.AppColors
import com.example.sdmenswear.components.AppStatCard

data class QuickAction(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@Composable
fun ShopScreen(
    innerPadding: PaddingValues = PaddingValues(),
    totalShops: Int,
    totalEmployees: Int,
    attendanceToday: String,
    pendingSalaries: String,
    onTakeAttendanceClick: () -> Unit = {},
    onAddEmployeeClick: () -> Unit = {},
    onAddAdvancePaymentClick: () -> Unit = {},
    onViewSalaryReportsClick: () -> Unit = {}
) {
    val quickActions = listOf(
        QuickAction(
            title = "Take Attendance",
            icon = Icons.Default.DateRange,
            onClick = onTakeAttendanceClick
        ),
        QuickAction(
            title = "Add Employee",
            icon = Icons.Default.Person,
            onClick = onAddEmployeeClick
        ),
        QuickAction(
            title = "Add Advance Payment",
            icon = Icons.Default.Person,
            onClick = onAddAdvancePaymentClick
        ),
        QuickAction(
            title = "View Salary Reports",
            icon = Icons.Default.Person,
            onClick = onViewSalaryReportsClick
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Quick Actions Section
        Text(
            text = "Quick Actions",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            ),
            color = AppColors.OnSurface
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 0.dp)
        ) {
            items(quickActions) { action ->
                AppActionCard(
                    title = action.title,
                    icon = action.icon,
                    onClick = action.onClick,
                    modifier = Modifier.width(120.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Stats Section
        Text(
            text = "Overview",
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp
            ),
            color = AppColors.OnSurface
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.height(280.dp)
        ) {
            items(
                listOf(
                    "Total Shops" to totalShops.toString(),
                    "Total Employees" to totalEmployees.toString(),
                    "Today's Attendance" to attendanceToday,
                    "Pending Salaries" to pendingSalaries
                )
            ) { (label, value) ->
                AppStatCard(
                    label = label,
                    value = value
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShopScreenPreview() {
    MaterialTheme {
        ShopScreen(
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
