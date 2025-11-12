package com.example.prm392demo.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.prm392demo.navigation.Screen

data class AppFeature(
    val title: String,
    val description: String,
    val icon: ImageVector,
    val screen: Screen
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val features = listOf(
        AppFeature(
            title = "Introduction to Android",
            description = "Hello World and Android basics",
            icon = Icons.Default.Info,
            screen = Screen.Introduction
        ),
        AppFeature(
            title = "Welcome App",
            description = "Event handling and basic UI interactions",
            icon = Icons.Default.Home,
            screen = Screen.WelcomeApp
        ),
        AppFeature(
            title = "Tip Calculator",
            description = "Calculate tips with real-time updates",
            icon = Icons.Default.Calculate,
            screen = Screen.TipCalculator
        ),
        AppFeature(
            title = "Flag Quiz",
            description = "Test your knowledge of world flags",
            icon = Icons.Default.Flag,
            screen = Screen.FlagQuiz
        ),
        AppFeature(
            title = "Cannon Game",
            description = "Classic cannon shooting game",
            icon = Icons.Default.Games,
            screen = Screen.CannonGame
        ),
        AppFeature(
            title = "Doodle App",
            description = "Draw and create artwork",
            icon = Icons.Default.Brush,
            screen = Screen.DoodleApp
        ),
        AppFeature(
            title = "Address Book",
            description = "Manage contacts with SQLite database",
            icon = Icons.Default.Contacts,
            screen = Screen.AddressBook
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PRM392 Demo App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Choose a Feature",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
                Text(
                    text = "Based on 'Android: How to Program' by Deitel",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            items(features) { feature ->
                FeatureCard(
                    feature = feature,
                    onClick = { navController.navigate(feature.screen.route) }
                )
            }
        }
    }
}

@Composable
fun FeatureCard(
    feature: AppFeature,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = feature.icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = feature.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = feature.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
