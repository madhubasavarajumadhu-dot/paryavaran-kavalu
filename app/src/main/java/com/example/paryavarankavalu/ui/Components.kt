package com.example.paryavarankavalu.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paryavarankavalu.ui.theme.AppColors

@Composable
fun StatusBadge(status: String) {
    val color = when (status) {
        "Cleaned" -> AppColors.cleaned
        "Pending" -> AppColors.pending
        else -> AppColors.info
    }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.1f)
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
    }
}

@Composable
fun BottomNavBar(active: Screen, onNavigate: (Screen) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem("🏠", "Home", active == Screen.Home) { onNavigate(Screen.Home) }
            NavItem("📸", "Report", active == Screen.Report) { onNavigate(Screen.Report) }
            NavItem("🌳", "Eco", active == Screen.PlantATree) { onNavigate(Screen.PlantATree) }
            NavItem("👤", "Profile", active == Screen.Profile) { onNavigate(Screen.Profile) }
        }
    }
}

@Composable
fun NavItem(icon: String, label: String, isActive: Boolean, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(icon, fontSize = 20.sp, color = if (isActive) AppColors.primary else Color.Gray)
        Text(
            label,
            fontSize = 10.sp,
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal,
            color = if (isActive) AppColors.primary else Color.Gray
        )
    }
}

data class ReportData(
    val photo: String,
    val address: String,
    val status: String,
    val reporter: String,
    val time: String
)

val MOCK_REPORTS = listOf(
    ReportData("🗑️", "MG Road, Bangalore", "Pending", "Rahul S.", "2h ago"),
    ReportData("📦", "Indiranagar, 12th Main", "Cleaned", "Sneha K.", "5h ago"),
    ReportData("🍂", "Koramangala 4th Block", "Pending", "Amit P.", "1d ago")
)
