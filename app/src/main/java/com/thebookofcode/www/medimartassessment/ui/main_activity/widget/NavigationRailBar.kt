package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home.navItems

@Composable
fun NavigationRailBar(
    selectedRoute: String,
    onNavigate: (String) -> Unit
) {
    NavigationRail {
        navItems.forEach { item ->
            NavigationRailItem(
                selected = selectedRoute == item.route,
                onClick = { onNavigate(item.route) },
                icon = { Icon(item.icon, contentDescription = stringResource(item.label)) },
                label = { Text(stringResource(item.label)) }
            )
        }
    }
}
