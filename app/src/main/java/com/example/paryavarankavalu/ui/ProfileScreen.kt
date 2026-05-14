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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paryavarankavalu.ui.theme.AppColors

@Composable
fun ProfileScreen(onNavigate: (Screen) -> Unit) {
    data class MenuItem(val icon: String, val label: String, val sub: String)

    val menuItems = listOf(
        MenuItem("🗺️", "My Reports",       "7 reports filed"),
        MenuItem("🔔", "Notifications",     "Report updates & alerts"),
        MenuItem("🌐", "Language",          "English / ಕನ್ನಡ"),
        MenuItem("📡", "Offline Data",      "Reports cached locally"),
        MenuItem("ℹ️", "About App",         "Swachh Bharat 2.0 initiative"),
        MenuItem("🔒", "Privacy Policy",    "Data & location usage")
    )

    val profileStats = listOf(
        Triple("📋", "7",   "Reports"),
        Triple("🌿", "320", "Eco-Karma"),
        Triple("✅", "3",   "Cleaned")
    )

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA))) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppColors.primary, AppColors.primaryLight)))
                .padding(20.dp, 20.dp, 20.dp, 32.dp)
        ) {
            Column {
                Text("👤 Profile", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(bottom = 16.dp))
                Row(
                    verticalAlignment     = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier         = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.2f))
                            .border(3.dp, Color.White.copy(alpha = 0.5f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) { Text("👩", fontSize = 40.sp) }
                    Column {
                        Text("Kaveri Nair", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                        Text("🌿 Reporter Level", color = AppColors.accent, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("+91 98765 43210", color = Color.White.copy(alpha = 0.7f), fontSize = 12.sp)
                    }
                }
            }
        }

        // Stats cards (overlapping header)
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .offset(y = (-16).dp)
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            profileStats.forEach { (icon, value, label) ->
                Surface(
                    modifier        = Modifier.weight(1f),
                    shape           = RoundedCornerShape(14.dp),
                    color           = Color.White,
                    shadowElevation = 4.dp
                ) {
                    Column(
                        modifier            = Modifier.padding(12.dp, 12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(icon, fontSize = 20.sp)
                        Text(value, fontSize = 18.sp, fontWeight = FontWeight.Black, color = AppColors.textPrimary)
                        Text(label, fontSize = 10.sp, color = AppColors.textMuted)
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(start = 16.dp, end = 16.dp, bottom = 16.dp)
        ) {
            // Language toggle
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, modifier = Modifier.fillMaxWidth().padding(bottom = 14.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("🌐 Language / ಭಾಷೆ", fontSize = 13.sp, fontWeight = FontWeight.ExtraBold, color = AppColors.textPrimary, modifier = Modifier.padding(bottom = 10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("English" to true, "ಕನ್ನಡ" to false).forEach { (lang, isActive) ->
                            Button(
                                onClick  = {},
                                modifier = Modifier.weight(1f).height(44.dp),
                                shape    = RoundedCornerShape(10.dp),
                                colors   = ButtonDefaults.buttonColors(
                                    containerColor = if (isActive) AppColors.primary else Color(0xFFF0F0F0)
                                )
                            ) {
                                Text(lang, color = if (isActive) Color.White else AppColors.textPrimary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            menuItems.forEach { m ->
                Surface(
                    modifier        = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                        .clickable {},
                    shape           = RoundedCornerShape(14.dp),
                    color           = Color.White,
                    shadowElevation = 1.dp
                ) {
                    Row(
                        modifier          = Modifier.padding(16.dp, 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(m.icon, fontSize = 22.sp, modifier = Modifier.width(36.dp), textAlign = TextAlign.Center)
                        Column(modifier = Modifier.weight(1f)) {
                            Text(m.label, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = AppColors.textPrimary)
                            Text(m.sub, fontSize = 11.sp, color = AppColors.textMuted)
                        }
                        Text("›", fontSize = 18.sp, color = AppColors.textMuted)
                    }
                }
            }

            // App footer
            Surface(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                shape    = RoundedCornerShape(14.dp),
                color    = Color(0xFFE8F5E9)
            ) {
                Column(
                    modifier            = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🌍", fontSize = 24.sp)
                    Text("Swachh Bharat 2.0", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AppColors.primary)
                    Text("App v1.0.0 · Paryavaran Kavalu", fontSize = 11.sp, color = AppColors.textMuted)
                }
            }

            Spacer(Modifier.height(12.dp))

            Button(
                onClick  = {},
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape    = RoundedCornerShape(14.dp),
                colors   = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE))
            ) {
                Text("🚪 Logout", color = Color(0xFFC62828), fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }

        BottomNavBar(active = Screen.Profile, onNavigate = onNavigate)
    }
}
