package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home

import android.app.Activity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.MainActivityNavGraph

@Composable
fun MainActivityScreen(
    activity: Activity,
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val navController = rememberNavController()

    LaunchedEffect(state.selectedRoute) {
        navController.navigate(state.selectedRoute) {
            launchSingleTop = true
            popUpTo(navController.graph.startDestinationId) {
                saveState = true
            }
            restoreState = true
        }
    }

    AdaptiveNavigation(
        selectedRoute = state.selectedRoute,
        onNavigate = { route ->
            viewModel.process(MainIntent.Navigate(route))
        },
        activity = activity
    ) {
        MainActivityNavGraph(
            navController = navController,
            startDestination = NavigationItem.Search.route,
            mainViewModel = viewModel
        )
    }
}
