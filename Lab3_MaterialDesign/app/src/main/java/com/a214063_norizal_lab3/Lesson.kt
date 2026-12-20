package com.a214063_norizal_lab3

// Lab 3: one data class describes every lesson, so every lesson card
// is drawn from the same Material Card template (consistent design).
data class Lesson(
    val emoji: String,
    val title: String,
    val description: String,
    val xp: Int,
    val status: LessonStatus
)

// The 3 states a lesson can be in (same as the ✓ / ★ / 🔒 circles in Lab 2)
enum class LessonStatus(val label: String) {
    DONE("Completed"),
    CURRENT("Up next"),
    LOCKED("Locked")
}

val lessons = listOf(
    Lesson("👋", "Greetings", "Say hello and goodbye, and introduce yourself politely.", 10, LessonStatus.DONE),
    Lesson("🍎", "Food & Drinks", "Order food and talk about what you like to eat and drink.", 10, LessonStatus.DONE),
    Lesson("👪", "Family", "Name the people in your family and describe them.", 15, LessonStatus.DONE),
    Lesson("🏫", "At School", "Classroom words: library, teacher, homework and more.", 15, LessonStatus.CURRENT),
    Lesson("🚌", "Getting Around", "Ask for directions and take the bus or train.", 20, LessonStatus.LOCKED),
    Lesson("🛒", "Shopping", "Ask for prices and sizes, and pay at the counter.", 20, LessonStatus.LOCKED),
    Lesson("🏆", "Unit Review", "A mix of everything in Unit 1. Pass it to unlock Unit 2!", 30, LessonStatus.LOCKED)
)
