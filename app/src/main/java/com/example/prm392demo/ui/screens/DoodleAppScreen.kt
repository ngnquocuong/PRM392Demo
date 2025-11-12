package com.example.prm392demo.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class PathProperties(
    val path: Path,
    val color: Color,
    val strokeWidth: Float
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoodleAppScreen(navController: NavController) {
    var paths by remember { mutableStateOf(listOf<PathProperties>()) }
    var currentPath by remember { mutableStateOf<Path?>(null) }
    var currentColor by remember { mutableStateOf(Color.Black) }
    var strokeWidth by remember { mutableFloatStateOf(10f) }
    var showColorPicker by remember { mutableStateOf(false) }
    var drawTrigger by remember { mutableStateOf(0) }

    val colors = listOf(
        Color.Black, Color.Red, Color.Blue, Color.Green,
        Color.Yellow, Color.Magenta, Color.Cyan, Color(0xFFFF9800)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Doodle App") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showColorPicker = !showColorPicker }) {
                        Icon(
                            Icons.Default.Palette,
                            contentDescription = "Color",
                            tint = currentColor
                        )
                    }
                    IconButton(onClick = {
                        paths = emptyList()
                        currentPath = null
                    }) {
                        Icon(Icons.Default.Delete, contentDescription = "Clear")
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
            // Color picker
            AnimatedVisibility(visible = showColorPicker) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text("Select Color", style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            colors.forEach { color ->
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .background(
                                            color = color,
                                            shape = MaterialTheme.shapes.small
                                        )
                                        .then(
                                            if (color == currentColor) {
                                                Modifier.padding(4.dp)
                                            } else {
                                                Modifier
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    IconButton(
                                        onClick = { currentColor = color },
                                        modifier = Modifier.fillMaxSize()
                                    ) {
                                        if (color == currentColor) {
                                            Icon(
                                                Icons.Default.Check,
                                                contentDescription = null,
                                                tint = if (color == Color.Black || color == Color.Blue)
                                                    Color.White else Color.Black
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Brush size control
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Brush Size")
                        Box(
                            modifier = Modifier
                                .size(strokeWidth.dp)
                                .background(currentColor, shape = MaterialTheme.shapes.small)
                        )
                    }
                    Slider(
                        value = strokeWidth,
                        onValueChange = { strokeWidth = it },
                        valueRange = 2f..50f,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Drawing canvas
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(Unit) {
                            detectDragGestures(
                                onDragStart = { offset ->
                                    currentPath = Path().apply {
                                        moveTo(offset.x, offset.y)
                                    }
                                    drawTrigger++
                                },
                                onDrag = { change, _ ->
                                    currentPath?.lineTo(
                                        change.position.x,
                                        change.position.y
                                    )
                                    drawTrigger++
                                },
                                onDragEnd = {
                                    currentPath?.let { path ->
                                        paths = paths + PathProperties(
                                            path = path,
                                            color = currentColor,
                                            strokeWidth = strokeWidth
                                        )
                                    }
                                    currentPath = null
                                    drawTrigger++
                                }
                            )
                        }
                ) {
                    // Force redraw when drawTrigger changes
                    drawTrigger
                    // Draw all completed paths
                    paths.forEach { pathProperty ->
                        drawPath(
                            path = pathProperty.path,
                            color = pathProperty.color,
                            style = Stroke(
                                width = pathProperty.strokeWidth,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }

                    // Draw current path being drawn
                    currentPath?.let { path ->
                        drawPath(
                            path = path,
                            color = currentColor,
                            style = Stroke(
                                width = strokeWidth,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }
                }
            }

            // Instructions
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Brush, contentDescription = null)
                        Text("Draw on the canvas above")
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Chapter 7: Drawing app, Path, Canvas, MotionEvent handling",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
