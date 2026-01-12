package com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product

import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.CART_REVIEW_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.PRODUCT_OVERVIEW_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.PRODUCT_PURCHASE_ROUTE
import com.thebookofcode.www.medimartassessment.data.NavigationConstants.Companion.SHOPPING_CART_ROUTE

sealed class ProductRoutes (val route: String){
    data object ProductOverview : ProductRoutes(PRODUCT_OVERVIEW_ROUTE)
    data object ProductPurchase : ProductRoutes(PRODUCT_PURCHASE_ROUTE)
    data object CartReview : ProductRoutes(CART_REVIEW_ROUTE)
    data object ShoppingCart : ProductRoutes(SHOPPING_CART_ROUTE)
}