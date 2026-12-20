package com.a214063_norizal_lab2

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
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalFocusManager

// ---- My own brand colours (different from the original app) ----
private val Cream = Color(0xFFFFF8F0)
private val Purple = Color(0xFF6C4DF4)
private val Orange = Color(0xFFFF9F1C)
private val Grey = Color(0xFFD9D4CC)
private val Ink = Color(0xFF2B2540)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { LearnLeafHome() } }
    }
}

// Whole screen: a Column stacks the parts from top to bottom
@Composable
fun LearnLeafHome() {
    // ---- LAB 2: STATE ----
    // State hoisting: the state lives here, at the top, so both the
    // TextField and the Button below can share it.
    var name by remember { mutableStateOf("") }      // what the user is typing
    var greeting by remember { mutableStateOf("") }  // message shown after clicking

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cream)
            .statusBarsPadding()
    ) {
        TopStatusBar()
        WelcomeCard(
            name = name,
            greeting = greeting,
            onNameChange = { newText -> name = newText },
            onStartClick = {
                greeting = if (name.isBlank()) {
                    "Please type your name first 🙂"
                } else {
                    "Welcome back, ${name.trim()}! Keep your 12-day streak going 🔥"
                }
            }
        )
        UnitBanner()
        // weight(1f) makes the lesson path take all the remaining height
        LessonPath(modifier = Modifier.weight(1f))
        BottomNavBar()
    }
}

// LAB 2: the interactive part — one TextField + one Button
// It does not own any state: it receives the values and reports events up (state hoisting).
@Composable
fun WelcomeCard(
    name: String,
    greeting: String,
    onNameChange: (String) -> Unit,
    onStartClick: () -> Unit
) {
    val focusManager = LocalFocusManager.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 12.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(Color.White)
            .padding(14.dp)
    ) {
        Text("Student: A214063", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Purple)
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = name,                 // shows the current state
                onValueChange = onNameChange, // every key press updates the state
                label = { Text("Your name") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Button(
                onClick = {
                    onStartClick()
                    focusManager.clearFocus()  // hide the keyboard
                },
                colors = ButtonDefaults.buttonColors(containerColor = Orange)
            ) {
                Text("Start", fontWeight = FontWeight.Bold)
            }
        }
        // Dynamic UI: this Text only appears after the button is clicked
        if (greeting.isNotEmpty()) {
            Text(
                greeting,
                modifier = Modifier.padding(top = 8.dp),
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = Ink
            )
        }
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
                Text("Learn the Basics", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, fontFamily = FontFamily.Serif)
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
