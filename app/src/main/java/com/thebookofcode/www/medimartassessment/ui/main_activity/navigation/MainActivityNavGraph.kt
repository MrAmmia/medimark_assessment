package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home.NavigationItem
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product.productNavGraph

@Composable
fun MainActivityNavGraph(
    navController: NavHostController,
    startDestination: String,
    mainViewModel: MainViewModel
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(NavigationItem.Home.route) { BlankScreen() }
        composable(NavigationItem.Profile.route) { BlankScreen() }
        composable(NavigationItem.More.route) { BlankScreen() }
        productNavGraph(navController,mainViewModel)
        composable(NavigationItem.Shop.route) { BlankScreen() }
    }
}


@Composable
fun BlankScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = stringResource(R.string.blank_screen))
    }
}

@Composable
fun BlankScreen2() {
    Box(
        modifier = Modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = stringResource(R.string.app_name))
    }
}