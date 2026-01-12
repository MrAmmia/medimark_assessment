package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.BlankScreen2
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home.NavigationItem
import com.thebookofcode.www.medimartassessment.ui.main_activity.screens.CartReviewScreen
import com.thebookofcode.www.medimartassessment.ui.main_activity.screens.ProductOverviewScreen
import com.thebookofcode.www.medimartassessment.ui.main_activity.screens.ProductPurchaseScreen
import com.thebookofcode.www.medimartassessment.ui.main_activity.screens.ShoppingCartScreen

fun NavGraphBuilder.productNavGraph(
    navController: NavHostController,
    viewModel: MainViewModel
){
    navigation(
        startDestination = ProductRoutes.ProductOverview.route,
        route = NavigationItem.Search.route
    ){
        composable(ProductRoutes.ProductOverview.route){ ProductOverviewScreen(navController,viewModel) }
        composable(ProductRoutes.ProductPurchase.route){ ProductPurchaseScreen(navController,viewModel) }
        composable(ProductRoutes.CartReview.route){ CartReviewScreen(navController,viewModel) }
        composable(ProductRoutes.ShoppingCart.route){ ShoppingCartScreen(navController,viewModel) }
    }
}