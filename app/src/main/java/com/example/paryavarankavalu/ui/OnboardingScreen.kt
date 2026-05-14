package com.example.paryavarankavalu.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.paryavarankavalu.ui.theme.AppColors

@Composable
fun OnboardingScreen(onDone: () -> Unit) {
    data class OnboardStep(val icon: String, val title: String, val desc: String, val bg: Color)

    val steps = listOf(
        OnboardStep("📸", "Spot It, Report It",
            "See a waste blackspot? Take a photo and report it in seconds. Help keep your community clean.",
            Color(0xFFE8F5E9)),
        OnboardStep("📍", "Auto Geo-Tagging",
            "Your exact GPS location is automatically captured so cleanup volunteers can find the spot fast.",
            Color(0xFFE3F2FD)),
        OnboardStep("🗺️", "Cleanliness Map",
            "View all reports on a live map. Red pins = pending cleanup. Green pins = mission accomplished!",
            Color(0xFFFFF3E0)),
        OnboardStep("🌿", "Earn Eco-Karma",
            "Every verified report earns you Eco-Karma points. Climb the leaderboard and protect the planet!",
            Color(0xFFF3E5F5))
    )

    var step by remember { mutableIntStateOf(0) }
    val s = steps[step]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(s.bg)
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Skip button
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = onDone) {
                Text("Skip", color = AppColors.textMuted, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(Modifier.weight(1f))

        Text(text = s.icon, fontSize = 96.sp)
        Spacer(Modifier.height(24.dp))
        Text(
            text       = s.title,
            fontSize   = 26.sp,
            fontWeight = FontWeight.Black,
            textAlign  = TextAlign.Center,
            color      = AppColors.textPrimary
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text      = s.desc,
            fontSize  = 15.sp,
            textAlign = TextAlign.Center,
            color     = AppColors.textSecondary,
            lineHeight= 22.sp
        )

        Spacer(Modifier.weight(1f))

        // Dots
        Row(
            modifier              = Modifier.padding(bottom = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            steps.forEachIndexed { i, _ ->
                Box(
                    modifier = Modifier
                        .width(if (i == step) 24.dp else 8.dp)
                        .height(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (i == step) AppColors.primary else Color(0xFFCCCCCC))
                )
            }
        }

        Button(
            onClick = { if (step < steps.size - 1) step++ else onDone() },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape  = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.primary)
        ) {
            Text(
                text       = if (step < steps.size - 1) "Next →" else "Get Started 🌍",
                fontSize   = 16.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}
