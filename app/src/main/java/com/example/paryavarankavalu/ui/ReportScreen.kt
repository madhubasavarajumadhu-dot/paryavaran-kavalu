package com.example.paryavarankavalu.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paryavarankavalu.ui.theme.AppColors

@Composable
fun ReportScreen(onNavigate: (Screen) -> Unit) {
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("Fetching GPS...") }

    Column(modifier = Modifier.fillMaxSize().background(AppColors.bg)) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = AppColors.primary,
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { onNavigate(Screen.Home) }) {
                    Text("←", color = Color.White, fontSize = 24.sp)
                }
                Text(
                    "Report Blackspot",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Camera Placeholder
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clickable { /* Trigger Camera */ },
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(2.dp, AppColors.primary.copy(alpha = 0.3f))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("📸", fontSize = 48.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("Tap to take a photo", color = AppColors.primary, fontWeight = FontWeight.Bold)
                    Text("Evidence helps faster cleanup", fontSize = 12.sp, color = AppColors.textMuted)
                }
            }

            // Location Info
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("📍", fontSize = 24.sp)
                    Column {
                        Text("Location Captured", fontSize = 12.sp, color = AppColors.textMuted)
                        Text(location, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textPrimary)
                    }
                }
            }

            // Description
            Column {
                Text(
                    "Description (Optional)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = AppColors.textPrimary,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    placeholder = { Text("What's the issue? (e.g. Garbage pile, construction waste)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    shape = RoundedCornerShape(12.dp)
                )
            }

            Spacer(Modifier.weight(1f))

            Button(
                onClick = { onNavigate(Screen.Home) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.primary)
            ) {
                Text("Submit Report 🚀", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        BottomNavBar(active = Screen.Report, onNavigate = onNavigate)
    }
}
