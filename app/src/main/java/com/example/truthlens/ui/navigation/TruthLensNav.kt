package com.example.truthlens.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.truthlens.TruthLensViewModel
import com.example.truthlens.ui.components.LensIcon
import com.example.truthlens.ui.screens.atlas.AtlasScreen
import com.example.truthlens.ui.screens.berean.BereanLabScreen
import com.example.truthlens.ui.screens.examine.ExamineScreen
import com.example.truthlens.ui.screens.home.HomeScreen
import com.example.truthlens.ui.screens.investigations.InvestigationsListScreen
import com.example.truthlens.ui.screens.profile.ProfileDialog
import com.example.ui.theme.TruthLensGold
import com.example.ui.theme.TruthLensNavyDark

enum class MainDestination(val route: String, val label: String, val icon: ImageVector) {
    HOME("home", "Home", Icons.Default.Home),
    EXAMINE("examine", "Examine", Icons.Default.Search),
    BEREAN("berean", "Berean Lab", Icons.Default.Science),
    ATLAS("atlas", "Atlas", Icons.Default.Hub),
    INVESTIGATIONS("investigations", "Library", Icons.Default.FolderOpen)
}

@Composable
fun TruthLensApp(viewModel: TruthLensViewModel) {
    var currentDestination by rememberSaveable { mutableStateOf(MainDestination.HOME) }
    val showProfileDialog by viewModel.showProfileDialog.collectAsState()

    BackHandler(enabled = currentDestination != MainDestination.HOME) {
        currentDestination = MainDestination.HOME
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isExpanded = maxWidth >= 720.dp

        if (isExpanded) {
            // Adaptive Tablet / Expanded Layout with Navigation Rail
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    modifier = Modifier
                        .fillMaxHeight()
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .testTag("tablet_navigation_rail"),
                    containerColor = MaterialTheme.colorScheme.surface,
                    header = {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(vertical = 12.dp)
                        ) {
                            LensIcon(size = 40.dp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "TRUTH LENS",
                                style = MaterialTheme.typography.labelSmall,
                                color = TruthLensGold
                            )
                        }
                    }
                ) {
                    MainDestination.values().forEach { destination ->
                        val isSelected = currentDestination == destination
                        NavigationRailItem(
                            selected = isSelected,
                            onClick = { currentDestination = destination },
                            icon = {
                                Icon(
                                    imageVector = destination.icon,
                                    contentDescription = destination.label
                                )
                            },
                            label = {
                                Text(
                                    text = destination.label,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = TruthLensNavyDark,
                                selectedTextColor = TruthLensGold,
                                indicatorColor = TruthLensGold,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.testTag("rail_item_${destination.route}")
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(modifier = Modifier.widthIn(max = 900.dp).fillMaxSize()) {
                        ScreenContent(
                            destination = currentDestination,
                            viewModel = viewModel,
                            onNavigate = { currentDestination = it }
                        )
                    }
                }
            }
        } else {
            // Phone / Standard Portrait Layout with Bottom Navigation Bar
            Scaffold(
                bottomBar = {
                    NavigationBar(
                        modifier = Modifier
                            .fillMaxWidth()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                            .testTag("bottom_nav_bar"),
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 6.dp
                    ) {
                        MainDestination.values().forEach { destination ->
                            val isSelected = currentDestination == destination
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { currentDestination = destination },
                                icon = {
                                    Icon(
                                        imageVector = destination.icon,
                                        contentDescription = destination.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = destination.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = TruthLensNavyDark,
                                    selectedTextColor = TruthLensGold,
                                    indicatorColor = TruthLensGold,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag("nav_item_${destination.route}")
                            )
                        }
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    ScreenContent(
                        destination = currentDestination,
                        viewModel = viewModel,
                        onNavigate = { currentDestination = it }
                    )
                }
            }
        }

        if (showProfileDialog) {
            ProfileDialog(
                viewModel = viewModel,
                onDismiss = { viewModel.toggleProfileDialog(false) }
            )
        }
    }
}

@Composable
private fun ScreenContent(
    destination: MainDestination,
    viewModel: TruthLensViewModel,
    onNavigate: (MainDestination) -> Unit
) {
    when (destination) {
        MainDestination.HOME -> HomeScreen(
            viewModel = viewModel,
            onNavigateToExamine = { onNavigate(MainDestination.EXAMINE) },
            onNavigateToBerean = { onNavigate(MainDestination.BEREAN) },
            onNavigateToAtlas = { onNavigate(MainDestination.ATLAS) },
            onNavigateToInvestigations = { onNavigate(MainDestination.INVESTIGATIONS) }
        )
        MainDestination.EXAMINE -> ExamineScreen(
            viewModel = viewModel,
            onNavigateHome = { onNavigate(MainDestination.HOME) }
        )
        MainDestination.BEREAN -> BereanLabScreen(
            viewModel = viewModel,
            onNavigateBack = { onNavigate(MainDestination.HOME) }
        )
        MainDestination.ATLAS -> AtlasScreen(
            viewModel = viewModel,
            onNavigateBack = { onNavigate(MainDestination.HOME) },
            onNavigateToExamine = { onNavigate(MainDestination.EXAMINE) }
        )
        MainDestination.INVESTIGATIONS -> InvestigationsListScreen(
            viewModel = viewModel,
            onNavigateToExamine = { onNavigate(MainDestination.EXAMINE) },
            onNavigateBack = { onNavigate(MainDestination.HOME) }
        )
    }
}
