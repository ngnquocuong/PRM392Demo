package com.example.prm392demo.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlin.math.*

data class Cannonball(
    var x: Float,
    var y: Float,
    var velocityX: Float,
    var velocityY: Float,
    var active: Boolean = true
)

data class Target(
    var x: Float,
    var y: Float,
    var active: Boolean = true
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CannonGameScreen(navController: NavController) {
    var cannonballs by remember { mutableStateOf(listOf<Cannonball>()) }
    var targets by remember { mutableStateOf(generateTargets()) }
    var score by remember { mutableIntStateOf(0) }
    var cannonAngle by remember { mutableFloatStateOf(-45f) }
    var gameRunning by remember { mutableStateOf(true) }

    LaunchedEffect(gameRunning) {
        while (gameRunning) {
            delay(16) // ~60 FPS

            // Update cannonballs
            val updatedBalls = mutableListOf<Cannonball>()
            cannonballs.forEach { ball ->
                if (ball.active) {
                    // Create new ball with updated position
                    val newX = ball.x + ball.velocityX
                    val newY = ball.y + ball.velocityY
                    val newVelocityY = ball.velocityY + 0.5f // Gravity

                    // Check bounds
                    var isActive = true
                    if (newX < 0 || newX > 1000 || newY > 1000 || newY < 0) {
                        isActive = false
                    }

                    // Check collision with targets
                    var hitTarget = false
                    targets.forEachIndexed { index, target ->
                        if (target.active && isActive) {
                            val distance = sqrt((newX - target.x).pow(2) + (newY - target.y).pow(2))
                            if (distance < 50) {
                                isActive = false
                                hitTarget = true
                                targets = targets.toMutableList().apply {
                                    this[index] = target.copy(active = false)
                                }
                                score += 10
                            }
                        }
                    }

                    if (isActive) {
                        updatedBalls.add(
                            Cannonball(
                                x = newX,
                                y = newY,
                                velocityX = ball.velocityX,
                                velocityY = newVelocityY,
                                active = true
                            )
                        )
                    }
                }
            }
            cannonballs = updatedBalls
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cannon Game") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        cannonballs = emptyList()
                        targets = generateTargets()
                        score = 0
                    }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Restart")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Score display
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Score: $score",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Text(
                        text = "Targets: ${targets.count { it.active }}",
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }

            // Game canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp)
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF87CEEB))
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                val angleRad = cannonAngle * PI / 180
                                val power = 15f
                                val barrelLength = 60f

                                // Calculate barrel tip position
                                val startX = 50f + (barrelLength * cos(angleRad)).toFloat()
                                val startY = 50f + (barrelLength * sin(angleRad)).toFloat()

                                cannonballs = cannonballs + Cannonball(
                                    x = startX,
                                    y = startY,
                                    velocityX = (power * cos(angleRad)).toFloat(),
                                    velocityY = (power * sin(angleRad)).toFloat()
                                )
                            }
                        }
                ) {
                    val scale = size.width / 1000f

                    // Draw ground
                    drawRect(
                        color = Color(0xFF8B4513),
                        topLeft = Offset(0f, size.height - 50 * scale),
                        size = androidx.compose.ui.geometry.Size(size.width, 50 * scale)
                    )

                    // Draw cannon
                    drawCannon(cannonAngle, scale, size.height)

                    // Draw cannonballs
                    cannonballs.forEach { ball ->
                        drawCircle(
                            color = Color.Black,
                            radius = 10 * scale,
                            center = Offset(ball.x * scale, size.height - ball.y * scale)
                        )
                    }

                    // Draw targets
                    targets.forEach { target ->
                        if (target.active) {
                            drawCircle(
                                color = Color.Red,
                                radius = 30 * scale,
                                center = Offset(target.x * scale, size.height - target.y * scale)
                            )
                            drawCircle(
                                color = Color.White,
                                radius = 20 * scale,
                                center = Offset(target.x * scale, size.height - target.y * scale)
                            )
                            drawCircle(
                                color = Color.Red,
                                radius = 10 * scale,
                                center = Offset(target.x * scale, size.height - target.y * scale)
                            )
                        }
                    }
                }
            }

            // Angle control
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Cannon Angle")
                        Text("${cannonAngle.toInt()}°")
                    }
                    Slider(
                        value = cannonAngle,
                        onValueChange = { cannonAngle = it },
                        valueRange = -80f..-10f,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            val angleRad = cannonAngle * PI / 180
                            val power = 15f
                            val barrelLength = 60f

                            // Calculate barrel tip position
                            val startX = 50f + (barrelLength * cos(angleRad)).toFloat()
                            val startY = 50f + (barrelLength * sin(angleRad)).toFloat()

                            cannonballs = cannonballs + Cannonball(
                                x = startX,
                                y = startY,
                                velocityX = (power * cos(angleRad)).toFloat(),
                                velocityY = (power * sin(angleRad)).toFloat()
                            )
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("FIRE!")
                    }
                }
            }

            Text(
                text = "Chapter 6: Canvas drawing, game loop, collision detection",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

fun DrawScope.drawCannon(angle: Float, scale: Float, height: Float) {
    val cannonX = 50 * scale
    val cannonY = height - 50 * scale
    val barrelLength = 60 * scale

    val angleRad = angle * PI / 180
    val endX = cannonX + (barrelLength * cos(angleRad)).toFloat()
    val endY = cannonY + (barrelLength * sin(angleRad)).toFloat()

    // Draw base
    drawCircle(
        color = Color.DarkGray,
        radius = 25 * scale,
        center = Offset(cannonX, cannonY)
    )

    // Draw barrel
    drawLine(
        color = Color.DarkGray,
        start = Offset(cannonX, cannonY),
        end = Offset(endX, endY),
        strokeWidth = 15 * scale
    )
}

fun generateTargets(): List<Target> {
    return listOf(
        Target(300f, 200f),
        Target(500f, 300f),
        Target(700f, 150f),
        Target(850f, 250f),
        Target(600f, 400f)
    )
}
