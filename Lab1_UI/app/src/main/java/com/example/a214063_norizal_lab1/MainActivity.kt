package com.example.a214063_norizal_lab1

import android.nfc.NfcAdapter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text

// ---- My own brand colours (different from the original app) ----
private val Cream = Color(0xFFFFF8F0)
private val Purple = Color(0xFF6C4DF4)
private val Orange = Color(0xFFFF9F1C)
private val Grey = Color(0xFFD9D4CC)
private val Ink = Color(0xFF2B2540)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LearnLeafHome() }
    }
}

// Whole screen: a Column stacks the 4 parts from top to bottom
@Composable
fun LearnLeafHome() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .statusBarsPadding()
    ) {
        TopStatusBar()
        UnitBanner()
        // weight(1f) makes the lesson path take all the remaining height
        LessonPath(modifier = Modifier.weight(1f))
        BottomNavBar()
    }
}

// Row: items placed side by side, spread across the width
@Composable
fun TopStatusBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("MY", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Ink)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(android.R.drawable.star_big_on),
                contentDescription = "Streak",
                modifier = Modifier.size(22.dp)
            )
            Text(" 12", fontWeight = FontWeight.Bold, color = Orange, fontSize = 16.sp)
        }
        Text("💎 340", fontWeight = FontWeight.Bold, color = Purple, fontSize = 16.sp)
        Text("❤ 5", fontWeight = FontWeight.Bold, color = Color(0xFFE63946), fontSize = 16.sp)
    }
}

// Row inside a rounded Box: text Column on the left, button Box on the right
@Composable
fun UnitBanner() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Purple)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("SECTION 1, UNIT 1", color = Color(0xFFD8CFFF), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("Learn the Basics", color = Color.Green, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, fontFamily = FontFamily.Serif)
            }
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF8E75FF)),
                contentAlignment = Alignment.Center
            ) {
                Text("☰", color = Color.White, fontSize = 20.sp)
            }
        }
    }
}

// Column: lessons stacked vertically; offset() shifts each one left/right to make a zig-zag path
@Composable
fun LessonPath(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        LessonNode("✓", Orange, 0)
        LessonNode("✓", Orange, 40)
        LessonNode("✓", Orange, 60)
        LessonNode("★", Purple, 40)   // current lesson
        LessonNode("🔒", Grey, 0)
        LessonNode("🔒", Grey, -40)
        LessonNode("🔒", Grey, -60)
    }
}

// Box: stacks a circle background and a symbol on top of each other, centred
@Composable
fun LessonNode(symbol: String, color: Color, xOffset: Int) {
    Box(
        modifier = Modifier
            .padding(vertical = 10.dp)
            .offset(x = xOffset.dp)
            .size(72.dp)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(symbol, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}

// Row of 5 tabs; each tab is a small Column (icon above, label below)
@Composable
fun BottomNavBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(vertical = 10.dp),
        horizontalArrangement = androidx.compose.foundation.layout.Arrangement.SpaceEvenly
    ) {
        NavItem("🏠", "Learn", true)
        NavItem("🎯", "Goals", false)
        NavItem("🏆", "Ranks", false)
        NavItem("🛍", "Shop", false)
        NavItem("👤", "Me", false)
    }
}

@Composable
fun NavItem(icon: String, label: String, selected: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 24.sp)
        Text(
            label,
            fontSize = 11.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) Purple else Ink
        )
    }
}
