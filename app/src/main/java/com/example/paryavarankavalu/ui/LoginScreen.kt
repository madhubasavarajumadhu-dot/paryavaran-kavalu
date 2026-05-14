package com.example.paryavarankavalu.ui

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
fun LoginScreen(onLogin: () -> Unit) {
    var phone by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // Header gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(listOf(AppColors.primary, AppColors.primaryLight)),
                    RoundedCornerShape(bottomStart = 40.dp, bottomEnd = 40.dp)
                )
                .padding(30.dp, 40.dp, 30.dp, 60.dp)
        ) {
            Column {
                Text("🌍", fontSize = 48.sp)
                Spacer(Modifier.height(12.dp))
                Text("Paryavaran Kavalu", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Black)
                Text("Join the cleanliness movement", color = Color.White.copy(alpha = 0.7f), fontSize = 13.sp)
            }
        }

        Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 20.dp)) {
            Card(
                shape     = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(8.dp),
                colors    = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    Text("Login with Phone", fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = AppColors.textPrimary)

                    Column {
                        Text(
                            "MOBILE NUMBER",
                            fontSize   = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color      = AppColors.textMuted
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFFF5F5F5)
                            ) {
                                Text(
                                    "+91",
                                    modifier   = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                    fontSize   = 15.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            OutlinedTextField(
                                value         = phone,
                                onValueChange = { phone = it },
                                placeholder   = { Text("Enter mobile number") },
                                modifier      = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(12.dp)),
                                singleLine    = true
                            )
                        }
                    }

                    Button(
                        onClick  = onLogin,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape    = RoundedCornerShape(14.dp),
                        colors   = ButtonDefaults.buttonColors(containerColor = AppColors.primary)
                    ) {
                        Text("Get OTP 📱", fontSize = 16.sp, fontWeight = FontWeight.ExtraBold)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Or continue as ", color = AppColors.textMuted, fontSize = 13.sp)
                TextButton(onClick = onLogin) {
                    Text("Guest", color = AppColors.primary, fontSize = 13.sp, fontWeight = FontWeight.ExtraBold)
                }
            }

            Spacer(Modifier.height(8.dp))

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = Color(0xFFE8F5E9)
            ) {
                Row(
                    modifier          = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("🌱", fontSize = 28.sp)
                    Column {
                        Text("1,240+ Reports Filed", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = AppColors.primary)
                        Text("Join 8,500+ environmental guardians", fontSize = 12.sp, color = AppColors.textMuted)
                    }
                }
            }
        }
    }
}

