package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Scaffold
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.BottomNavigationBar
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.NavigationRailBar

@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
fun AdaptiveNavigation(
    activity: Activity,
    selectedRoute: String,
    onNavigate: (String) -> Unit,
    content: @Composable () -> Unit
) {
    val windowSize = calculateWindowSizeClass(activity)
    when (windowSize.widthSizeClass) {
        WindowWidthSizeClass.Compact -> {
            Scaffold(
                bottomBar = {
                    BottomNavigationBar(
                        selectedRoute = selectedRoute,
                        onNavigate = onNavigate
                    )
                }
            ) {  innerPadding -> content() }
        }

        else -> {
            Row {
                NavigationRailBar(
                    selectedRoute = selectedRoute,
                    onNavigate = onNavigate
                )
                content()
            }
        }
    }
}