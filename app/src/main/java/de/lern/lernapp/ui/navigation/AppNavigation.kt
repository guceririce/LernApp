package de.lern.lernapp.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import de.lern.lernapp.data.model.JobPosting
import de.lern.lernapp.ui.assistant.WebApplyAssistantScreen
import de.lern.lernapp.ui.detail.JobDetailScreen
import de.lern.lernapp.ui.detail.JobDetailViewModel
import de.lern.lernapp.ui.feed.JobFeedScreen
import de.lern.lernapp.ui.feed.JobFeedViewModel
import de.lern.lernapp.ui.profile.ProfileScreen
import de.lern.lernapp.ui.profile.ProfileViewModel
import de.lern.lernapp.ui.tracker.TrackerScreen
import de.lern.lernapp.ui.tracker.TrackerViewModel

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Feed : Screen("feed", "Jobs", Icons.Default.Work)
    object Tracker : Screen("tracker", "Tracker", Icons.Default.ListAlt)
    object Profile : Screen("profile", "Profile", Icons.Default.Person)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppNavigation() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var selectedJob: JobPosting? by remember { mutableStateOf(null) }

    val feedViewModel: JobFeedViewModel = viewModel()
    val detailViewModel: JobDetailViewModel = viewModel()
    val trackerViewModel: TrackerViewModel = viewModel()
    val profileViewModel: ProfileViewModel = viewModel()

    val bottomNavScreens = listOf(Screen.Feed, Screen.Tracker, Screen.Profile)

    Scaffold(
        bottomBar = {
            if (currentRoute == Screen.Feed.route || currentRoute == Screen.Tracker.route || currentRoute == Screen.Profile.route) {
                NavigationBar {
                    bottomNavScreens.forEach { screen ->
                        NavigationBarItem(
                            icon = { Icon(screen.icon, contentDescription = screen.title) },
                            label = { Text(screen.title) },
                            selected = currentRoute == screen.route,
                            onClick = {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Feed.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Feed.route) {
                JobFeedScreen(
                    viewModel = feedViewModel,
                    onJobSelected = { job ->
                        selectedJob = job
                        navController.navigate("detail")
                    }
                )
            }

            composable("detail") {
                selectedJob?.let { job ->
                    JobDetailScreen(
                        job = job,
                        viewModel = detailViewModel,
                        onBackClicked = { navController.popBackStack() },
                        onOpenWebApply = { navController.navigate("web_apply") }
                    )
                }
            }

            composable("web_apply") {
                selectedJob?.let { job ->
                    val profile by profileViewModel.userProfile.collectAsState()
                    val coverLetter by detailViewModel.coverLetterText.collectAsState()

                    WebApplyAssistantScreen(
                        job = job,
                        userProfile = profile,
                        coverLetterText = coverLetter,
                        onBackClicked = { navController.popBackStack() }
                    )
                }
            }

            composable(Screen.Tracker.route) {
                TrackerScreen(viewModel = trackerViewModel)
            }

            composable(Screen.Profile.route) {
                ProfileScreen(viewModel = profileViewModel)
            }
        }
    }
}
