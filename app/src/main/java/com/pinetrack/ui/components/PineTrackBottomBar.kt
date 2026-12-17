package com.pinetrack.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pinetrack.R
import com.pinetrack.navigation.Screen

private val NavDarkGreen = Color(0xFF1F4E1F)
private val NavActivePill = Color(0xFFE7F3E2)
private val NavMuted = Color(0xFF64748B)
private val NavBorder = Color(0xFFDCE5D3)

data class BottomNavItem(
    val title: String,
    val route: String,
    val iconResId: Int
)

val bottomNavItems = listOf(
    BottomNavItem("Beranda", Screen.Home.route, R.drawable.ic_flaticon_home),
    BottomNavItem("Jadwal", Screen.Jadwal.route, R.drawable.ic_flaticon_calendar),
    BottomNavItem("Komunitas", Screen.Komunitas.route, R.drawable.ic_flaticon_community),
    BottomNavItem("Kebun", Screen.KebunOverview.route, R.drawable.ic_flaticon_farm)
)

@Composable
fun PineTrackBottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    onCameraClick: () -> Unit = { onNavigate(Screen.Dokumentasi.route) }
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .height(84.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        // Curved background bar
        Canvas(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(66.dp)
        ) {
            val w = size.width
            val h = size.height
            val center = w / 2f
            val notchRadius = 38.dp.toPx()
            val notchDepth = 26.dp.toPx()

            val path = Path().apply {
                moveTo(0f, 0f)
                lineTo(center - notchRadius * 1.45f, 0f)
                cubicTo(
                    center - notchRadius * 0.9f, 0f,
                    center - notchRadius * 0.85f, notchDepth,
                    center, notchDepth
                )
                cubicTo(
                    center + notchRadius * 0.85f, notchDepth,
                    center + notchRadius * 0.9f, 0f,
                    center + notchRadius * 1.45f, 0f
                )
                lineTo(w, 0f)
                lineTo(w, h)
                lineTo(0f, h)
                close()
            }

            drawPath(path = path, color = Color.White)

            val borderPath = Path().apply {
                moveTo(0f, 0f)
                lineTo(center - notchRadius * 1.45f, 0f)
                cubicTo(
                    center - notchRadius * 0.9f, 0f,
                    center - notchRadius * 0.85f, notchDepth,
                    center, notchDepth
                )
                cubicTo(
                    center + notchRadius * 0.85f, notchDepth,
                    center + notchRadius * 0.9f, 0f,
                    center + notchRadius * 1.45f, 0f
                )
                lineTo(w, 0f)
            }
            drawPath(
                path = borderPath,
                color = NavBorder,
                style = Stroke(width = 1.dp.toPx())
            )
        }

        // 4 Nav Items split around center FAB
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .height(66.dp)
                .padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                bottomNavItems.take(2).forEach { item ->
                    BottomNavButton(
                        item = item,
                        selected = currentRoute == item.route,
                        onClick = { onNavigate(item.route) }
                    )
                }
            }

            Spacer(modifier = Modifier.width(68.dp))

            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                bottomNavItems.drop(2).forEach { item ->
                    BottomNavButton(
                        item = item,
                        selected = currentRoute == item.route,
                        onClick = { onNavigate(item.route) }
                    )
                }
            }
        }

        // Protruding Center Camera Button
        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .offset(y = 2.dp)
                .size(54.dp)
                .shadow(elevation = 6.dp, shape = CircleShape)
                .clip(CircleShape)
                .background(NavDarkGreen)
                .clickable(onClick = onCameraClick),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.PhotoCamera,
                contentDescription = "Dokumentasi Kamera",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
private fun BottomNavButton(
    item: BottomNavItem,
    selected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (selected) NavActivePill else Color.Transparent)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(horizontal = 14.dp, vertical = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = item.iconResId),
            contentDescription = item.title,
            tint = if (selected) NavDarkGreen else NavMuted,
            modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.height(2.dp))
        Text(
            text = item.title,
            color = if (selected) NavDarkGreen else NavMuted,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
        )
    }
}
