package com.thebookofcode.www.medimartassessment.logic.state

import com.thebookofcode.www.medimartassessment.data.CartItem
import com.thebookofcode.www.medimartassessment.data.Product
import com.thebookofcode.www.medimartassessment.data.PurchaseDosage
import com.thebookofcode.www.medimartassessment.data.PurchaseOption
import com.thebookofcode.www.medimartassessment.data.amoxicillin
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.home.NavigationItem

sealed interface MainIntent {
    data class Navigate(val route: String) : MainIntent
    data class AddToCart(val cartItem: CartItem) : MainIntent
    data class RemoveFromCart(val cartItem: CartItem) : MainIntent
    data class SelectPurchaseOption(val purchaseOption: PurchaseOption) : MainIntent
    data class SelectDosage(val dosage: PurchaseDosage) : MainIntent
}

data class MainState(
    val selectedRoute: String = NavigationItem.Search.route,
    val currentCart: List<CartItem> = emptyList(),
    val currentProduct: Product = amoxicillin,
    val currentDosage: PurchaseDosage? = null,
    val currentQuantity: Int = 1,
    val currentPurchaseOption: PurchaseOption? = null
)
