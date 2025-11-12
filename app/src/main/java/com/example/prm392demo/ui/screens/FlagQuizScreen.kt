package com.example.prm392demo.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

data class FlagQuestion(
    val flag: String,
    val correctAnswer: String,
    val options: List<String>
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FlagQuizScreen(navController: NavController) {
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var showFeedback by remember { mutableStateOf(false) }
    var isCorrect by remember { mutableStateOf(false) }
    var quizCompleted by remember { mutableStateOf(false) }

    val questions = remember {
        listOf(
            FlagQuestion("🇺🇸", "United States", listOf("United States", "Liberia", "Malaysia", "Puerto Rico")),
            FlagQuestion("🇯🇵", "Japan", listOf("Japan", "Bangladesh", "Palau", "South Korea")),
            FlagQuestion("🇬🇧", "United Kingdom", listOf("United Kingdom", "Australia", "New Zealand", "Fiji")),
            FlagQuestion("🇫🇷", "France", listOf("France", "Netherlands", "Russia", "Croatia")),
            FlagQuestion("🇩🇪", "Germany", listOf("Germany", "Belgium", "Armenia", "Estonia")),
            FlagQuestion("🇨🇦", "Canada", listOf("Canada", "Peru", "Austria", "Latvia")),
            FlagQuestion("🇧🇷", "Brazil", listOf("Brazil", "Portugal", "Cape Verde", "Mozambique")),
            FlagQuestion("🇮🇹", "Italy", listOf("Italy", "Mexico", "Ireland", "Hungary")),
            FlagQuestion("🇦🇺", "Australia", listOf("Australia", "New Zealand", "United Kingdom", "Fiji")),
            FlagQuestion("🇨🇳", "China", listOf("China", "Vietnam", "Morocco", "Turkey"))
        ).shuffled()
    }

    LaunchedEffect(showFeedback) {
        if (showFeedback) {
            delay(1500)
            showFeedback = false
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
            } else {
                quizCompleted = true
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Flag Quiz") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (quizCompleted) {
            QuizResultScreen(
                score = score,
                totalQuestions = questions.size,
                onPlayAgain = {
                    currentQuestionIndex = 0
                    score = 0
                    quizCompleted = false
                    showFeedback = false
                }
            )
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LinearProgressIndicator(
                    progress = { (currentQuestionIndex + 1).toFloat() / questions.size },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Score: $score",
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(32.dp))

                Card(
                    modifier = Modifier
                        .size(200.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = questions[currentQuestionIndex].flag,
                            style = MaterialTheme.typography.displayLarge,
                            fontSize = androidx.compose.ui.unit.TextUnit(120f, androidx.compose.ui.unit.TextUnitType.Sp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Which country's flag is this?",
                    style = MaterialTheme.typography.titleLarge,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(24.dp))

                questions[currentQuestionIndex].options.forEach { option ->
                    Button(
                        onClick = {
                            if (!showFeedback) {
                                isCorrect = option == questions[currentQuestionIndex].correctAnswer
                                if (isCorrect) score++
                                showFeedback = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        enabled = !showFeedback,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = when {
                                showFeedback && option == questions[currentQuestionIndex].correctAnswer ->
                                    MaterialTheme.colorScheme.tertiary
                                showFeedback && option != questions[currentQuestionIndex].correctAnswer ->
                                    MaterialTheme.colorScheme.error
                                else -> MaterialTheme.colorScheme.primary
                            }
                        )
                    ) {
                        Text(
                            text = option,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                AnimatedVisibility(
                    visible = showFeedback,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isCorrect)
                                MaterialTheme.colorScheme.tertiaryContainer
                            else
                                MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = if (isCorrect) "✓ Correct!" else "✗ Wrong! It's ${questions[currentQuestionIndex].correctAnswer}",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(16.dp),
                            textAlign = TextAlign.Center,
                            color = if (isCorrect)
                                MaterialTheme.colorScheme.onTertiaryContainer
                            else
                                MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Chapter 5: Random logic, delayed actions, and quiz game",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun QuizResultScreen(
    score: Int,
    totalQuestions: Int,
    onPlayAgain: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Quiz Completed!",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(32.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Your Score",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "$score / $totalQuestions",
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "${(score.toFloat() / totalQuestions * 100).toInt()}%",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onPlayAgain,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Play Again",
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
    }
}
