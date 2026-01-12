package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.HOME_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.MORE_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.PROFILE_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.SEARCH_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.SHOP_ROUTE

sealed class NavigationItem(
    val route: String,
    @StringRes val label: Int,
    val icon: ImageVector
) {
    data object Home : NavigationItem(
        route = HOME_ROUTE,
        label = R.string.home,
        icon = Icons.Default.Home
    )

    data object Profile : NavigationItem(
        route = PROFILE_ROUTE,
        label = R.string.profile,
        icon = Icons.Default.Person
    )

    data object More : NavigationItem(
        route = MORE_ROUTE,
        label = R.string.more,
        icon = Icons.Default.Menu
    )

    data object Search : NavigationItem(
        route = SEARCH_ROUTE,
        label = R.string.search,
        icon = Icons.Default.Search
    )

    data object Shop : NavigationItem(
        route = SHOP_ROUTE,
        label = R.string.shop,
        icon = Icons.Default.ShoppingCart
    )
}

val navItems = listOf(
    NavigationItem.Home,
    NavigationItem.More,
    NavigationItem.Search,
    NavigationItem.Shop,
    NavigationItem.Profile
)