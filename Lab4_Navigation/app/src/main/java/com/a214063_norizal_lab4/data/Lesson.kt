package com.a214063_norizal_lab4.data

// One multiple-choice question
data class Question(
    val prompt: String,
    val options: List<String>,
    val answerIndex: Int          // position of the correct option in "options"
)

// One lesson card on the Home screen (from Lab 3) + its questions (new in Lab 4)
data class Lesson(
    val id: Int,
    val emoji: String,
    val title: String,
    val description: String,
    val xp: Int,                  // XP for a perfect score
    val questions: List<Question>
)

// Status is no longer hard-coded (Lab 3): HomeScreen works it out from the ViewModel state
enum class LessonStatus(val label: String) {
    DONE("Completed"),
    CURRENT("Up next"),
    LOCKED("Locked")
}

// Fixed app content, like DataSource in the Cupcake codelab
object DataSource {
    val lessons = listOf(
        Lesson(
            id = 1, emoji = "👋", title = "Greetings", xp = 10,
            description = "Say hello and goodbye, and introduce yourself politely.",
            questions = listOf(
                Question("What do you say when you meet someone in the morning?", listOf("Good night", "Good morning", "See you later"), 1),
                Question("Complete: \"Nice to ___ you!\"", listOf("meet", "eat", "seat"), 0),
                Question("A polite reply to \"How are you?\" is…", listOf("I'm fine, thank you.", "I am 20 years.", "Yes, please."), 0)
            )
        ),
        Lesson(
            id = 2, emoji = "🍎", title = "Food & Drinks", xp = 10,
            description = "Order food and talk about what you like to eat and drink.",
            questions = listOf(
                Question("Which one is a drink?", listOf("Bread", "Juice", "Rice"), 1),
                Question("Complete: \"Can I ___ a coffee, please?\"", listOf("have", "has", "having"), 0),
                Question("When you want to eat, you are…", listOf("thirsty", "sleepy", "hungry"), 2)
            )
        ),
        Lesson(
            id = 3, emoji = "👪", title = "Family", xp = 15,
            description = "Name the people in your family and describe them.",
            questions = listOf(
                Question("Your mother's mother is your…", listOf("aunt", "grandmother", "sister"), 1),
                Question("Your father's brother is your…", listOf("uncle", "cousin", "nephew"), 0),
                Question("Complete: \"This is ___ brother.\"", listOf("my", "me", "I"), 0)
            )
        ),
        Lesson(
            id = 4, emoji = "🏫", title = "At School", xp = 15,
            description = "Classroom words: library, teacher, homework and more.",
            questions = listOf(
                Question("Where do students borrow books?", listOf("Library", "Canteen", "Car park"), 0),
                Question("The person who teaches a class is a…", listOf("doctor", "teacher", "driver"), 1),
                Question("Complete: \"Please ___ your homework.\"", listOf("do", "does", "doing"), 0)
            )
        ),
        Lesson(
            id = 5, emoji = "🚌", title = "Getting Around", xp = 20,
            description = "Ask for directions and take the bus or train.",
            questions = listOf(
                Question("Which question asks for directions?", listOf("Where is the bus stop?", "What time is it?", "How old are you?"), 0),
                Question("The opposite of \"left\" is…", listOf("up", "right", "back"), 1),
                Question("You wait for a train at the…", listOf("station", "kitchen", "classroom"), 0)
            )
        ),
        Lesson(
            id = 6, emoji = "🛒", title = "Shopping", xp = 20,
            description = "Ask for prices and sizes, and pay at the counter.",
            questions = listOf(
                Question("Which question asks for the price?", listOf("How much is this?", "Where are you from?", "What is your name?"), 0),
                Question("The opposite of \"small\" is…", listOf("cheap", "large", "short"), 1),
                Question("Complete: \"Can I pay ___ card?\"", listOf("by", "on", "at"), 0)
            )
        ),
        Lesson(
            id = 7, emoji = "🏆", title = "Unit Review", xp = 30,
            description = "A mix of everything in Unit 1. Pass it to unlock Unit 2!",
            questions = listOf(
                Question("Choose the correct sentence.", listOf("She go to school.", "She goes to school.", "She going school."), 1),
                Question("What do you say when you leave?", listOf("Goodbye!", "Hello!", "Thank you!"), 0),
                Question("Your father's sister is your…", listOf("aunt", "uncle", "niece"), 0)
            )
        )
    )
}
