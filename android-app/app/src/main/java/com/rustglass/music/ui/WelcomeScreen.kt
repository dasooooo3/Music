package com.rustglass.music.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rustglass.music.theme.ThemeEngine

@Composable
fun WelcomeScreen(theme: ThemeEngine, onStart: () -> Unit) {
    val accent = theme.accentColor()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(Color(0xFF252126), Color(0xFF111215), Color(0xFF0D0E11))))
            .padding(horizontal = 28.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = "DARA STUDIO  PRESENTS",
            color = accent,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp,
            modifier = Modifier.padding(top = 18.dp),
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(188.dp)
                    .shadow(24.dp, CircleShape)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(Color(0xFF4A3032), Color(0xFF211D22), Color(0xFF111215))))
                    .border(1.dp, accent.copy(alpha = 0.55f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Box(
                    modifier = Modifier
                        .size(122.dp)
                        .border(1.dp, Color.White.copy(alpha = 0.14f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(
                        modifier = Modifier
                            .size(74.dp)
                            .background(Brush.linearGradient(listOf(Color(0xFFF3CDB1), accent, Color(0xFF623342))), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("RG", color = Color(0xFF241A19), fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, letterSpacing = 2.sp)
                    }
                }
            }

            Spacer(Modifier.height(34.dp))
            Text(
                text = "RUSTGLASS\nMUSIC",
                color = Color(0xFFF4F1F4),
                fontSize = 34.sp,
                lineHeight = 38.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 3.sp,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Your music. Your device. Your moment.",
                color = Color(0xFFB8B1B6),
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FeatureLabel("OFFLINE")
                FeatureLabel("PRIVATE")
                FeatureLabel("YOURS")
            }
            Spacer(Modifier.height(26.dp))
            Button(
                onClick = onStart,
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accent),
            ) {
                Text("ENTER THE PLAYER", color = Color(0xFF241A19), fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
            }
            Spacer(Modifier.height(16.dp))
            Text("A listening experience by Dara Studio", color = Color(0xFF85818A), fontSize = 11.sp)
        }
    }
}

@Composable
private fun FeatureLabel(label: String) {
    Text(label, color = Color(0xFFB8B1B6), fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.4.sp)
}
