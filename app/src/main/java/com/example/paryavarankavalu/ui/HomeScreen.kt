package com.example.paryavarankavalu.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paryavarankavalu.ui.theme.AppColors

@Composable
fun HomeScreen(onNavigate: (Screen) -> Unit) {
    data class StatItem(val label: String, val value: String, val icon: String, val color: Color)

    val stats = listOf(
        StatItem("My Reports", "7",   "📋", Color(0xFFE3F2FD)),
        StatItem("Eco-Karma",  "320", "🌿", Color(0xFFE8F5E9)),
        StatItem("Cleaned",    "3",   "✅", Color(0xFFF3E5F5)),
        StatItem("City Rank",  "#42", "🏆", Color(0xFFFFF3E0))
    )

    Column(modifier = Modifier.fillMaxSize().background(AppColors.bg)) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppColors.primary, AppColors.primaryLight)))
                .padding(20.dp, 16.dp, 20.dp, 24.dp)
        ) {
            Column {
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Good Morning 👋", color = Color.White.copy(alpha = 0.7f), fontSize = 13.sp)
                        Text("Kaveri Nair", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                    }
                    Box(
                        modifier            = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f)),
                        contentAlignment    = Alignment.Center
                    ) { Text("👤", fontSize = 22.sp) }
                }

                Spacer(Modifier.height(16.dp))

                // Eco-Karma progress
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White.copy(alpha = 0.15f)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier              = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("🌿 Eco-Karma Progress", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                            Text("320 / 500", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(Color.White.copy(alpha = 0.2f))
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(0.64f)
                                    .fillMaxHeight()
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(AppColors.accent)
                            )
                        }
                        Text(
                            "180 more points to reach Guardian level!",
                            color    = Color.White.copy(alpha = 0.6f),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 6.dp)
                        )
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // Stats grid
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                stats.take(2).forEach { s ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape    = RoundedCornerShape(16.dp),
                        color    = s.color
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(s.icon, fontSize = 24.sp)
                            Text(s.value, fontSize = 22.sp, fontWeight = FontWeight.Black, color = AppColors.textPrimary)
                            Text(s.label, fontSize = 12.sp, color = AppColors.textSecondary)
                        }
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                stats.drop(2).forEach { s ->
                    Surface(
                        modifier = Modifier.weight(1f),
                        shape    = RoundedCornerShape(16.dp),
                        color    = s.color
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(s.icon, fontSize = 24.sp)
                            Text(s.value, fontSize = 22.sp, fontWeight = FontWeight.Black, color = AppColors.textPrimary)
                            Text(s.label, fontSize = 12.sp, color = AppColors.textSecondary)
                        }
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            // Quick action button
            Button(
                onClick  = { onNavigate(Screen.Report) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                shape    = RoundedCornerShape(18.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                contentPadding = PaddingValues(0.dp)
            ) {
                Box(
                    modifier         = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(listOf(AppColors.accent, AppColors.primary)),
                            RoundedCornerShape(18.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(
                        verticalAlignment     = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("📸", fontSize = 24.sp)
                        Text("Report New Blackspot", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Text(
                "🗺️ Recent Community Reports",
                fontSize   = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color      = AppColors.textPrimary,
                modifier   = Modifier.padding(bottom = 12.dp)
            )

            MOCK_REPORTS.forEach { r ->
                Surface(
                    shape    = RoundedCornerShape(16.dp),
                    color    = Color.White,
                    shadowElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp)
                ) {
                    Row(
                        modifier          = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier         = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFF5F5F5)),
                            contentAlignment = Alignment.Center
                        ) { Text(r.photo, fontSize = 28.sp) }

                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                modifier              = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment     = Alignment.CenterVertically
                            ) {
                                Text(
                                    r.address.split(",")[0],
                                    fontSize   = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color      = AppColors.textPrimary
                                )
                                StatusBadge(r.status)
                            }
                            Text(
                                "by ${r.reporter} · ${r.time}",
                                fontSize = 11.sp,
                                color    = AppColors.textMuted,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                        }
                    }
                }
            }
        }

        BottomNavBar(active = Screen.Home, onNavigate = onNavigate)
    }
}
