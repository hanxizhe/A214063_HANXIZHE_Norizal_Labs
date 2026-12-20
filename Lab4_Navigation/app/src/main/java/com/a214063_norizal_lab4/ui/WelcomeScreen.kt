package com.a214063_norizal_lab4.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.a214063_norizal_lab4.ui.theme.LearnLeafTheme

// SCREEN 1 – Welcome: type your name and choose a daily goal.
// It has no state of its own: values come IN as parameters, events go OUT as lambdas.
@Composable
fun WelcomeScreen(
    name: String,
    dailyGoal: Int,
    onNameChange: (String) -> Unit,
    onGoalSelected: (Int) -> Unit,
    onContinueClicked: () -> Unit,
    modifier: Modifier = Modifier
) {
    // XP per day -> label (Duolingo-style goals)
    val goals = listOf(10 to "Casual", 20 to "Regular", 30 to "Serious", 50 to "Intense")

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "🍃", fontSize = 64.sp)
        Text(
            text = "Welcome to LearnLeaf",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            textAlign = TextAlign.Center
        )
        Text(
            text = "SDG 4 · Quality education for everyone, 5 minutes a day",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        ElevatedCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Student: A214063",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = name,                    // value is stored in the ViewModel
                    onValueChange = onNameChange,    // every key press -> viewModel.updateName()
                    label = { Text("Your name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Pick a daily goal", style = MaterialTheme.typography.titleMedium)
                goals.forEach { (xp, label) ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = dailyGoal == xp,
                                onClick = { onGoalSelected(xp) }
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = dailyGoal == xp,
                            onClick = { onGoalSelected(xp) }
                        )
                        Text(
                            text = label,
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = "$xp XP / day",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Button is disabled until a name is typed
        Button(
            onClick = onContinueClicked,
            enabled = name.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Continue")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    LearnLeafTheme {
        WelcomeScreen(
            name = "Hanxizhe",
            dailyGoal = 20,
            onNameChange = {},
            onGoalSelected = {},
            onContinueClicked = {}
        )
    }
}
