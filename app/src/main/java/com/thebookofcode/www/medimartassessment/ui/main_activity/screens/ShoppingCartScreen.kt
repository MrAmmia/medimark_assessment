package com.thebookofcode.www.medimartassessment.ui.main_activity.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.CartItem
import com.thebookofcode.www.medimartassessment.data._250mgPack
import com.thebookofcode.www.medimartassessment.data._250mgSachet
import com.thebookofcode.www.medimartassessment.data._500mgSachet
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product.ProductRoutes
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.BackArrow
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.CartListItem
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun ShoppingCartScreen(
    navController: NavController,
    viewModel: MainViewModel
) {
    val state by viewModel.state.collectAsState()
    var cartList by remember { mutableStateOf<List<CartItem>>(emptyList()) }

    var subtotal by remember { mutableStateOf(0.0) }
    LaunchedEffect(state.currentCart) {
        cartList = state.currentCart
        subtotal = state.currentCart.sumOf { it.product.price * it.quantity }
    }

    LaunchedEffect(cartList) {
        if (cartList.isEmpty()) {
            navController.popBackStack()
        }
    }

    val currency = "RWF"
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 60.dp)
                .align(Alignment.TopStart)
                .height(45.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {
            BackArrow { navController.popBackStack() }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = stringResource(R.string.shopping_cart),
                style = MaterialTheme.typography.titleLarge
            )
        }

        LazyColumn(
            modifier = Modifier
                .padding(top = 105.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                bottom = 120.dp
            )
        ) {
            item {
                Text(
                    text = stringResource(R.string.cart_items, cartList.size),
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            items(cartList){
                Box(modifier = Modifier.padding(top = 16.dp)){
                    CartListItem(
                        productName = "Amoxicillin",
                        cartItem = it,
                        onRemoveClick = {
                            viewModel.process(MainIntent.RemoveFromCart(it))
                        }
                    )
                }
            }

            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 30.dp)
                        .wrapContentHeight()
                        .background(
                            color = MedimartCustomColorsPalette.primaryColor.copy(alpha = 0.15f),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(vertical = 20.dp, horizontal = 16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.order_summary),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                        )
                    )

                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.subtotal),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "$currency $subtotal",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.delivery_fee),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "$currency 5.00",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                    HorizontalDivider(
                        modifier = Modifier.padding(top = 8.dp),
                        thickness = 1.dp,
                        color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.15f)
                    )
                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.total),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "$currency ${subtotal + 5.0}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }
                }
            }

            item {
                Button(
                    onClick = {},
                    modifier = Modifier
                        .padding(vertical = 16.dp)
                        .height(48.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MedimartCustomColorsPalette.primaryColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(
                        text = stringResource(R.string.proceed_to_checkout)
                    )
                }
                Button(
                    onClick = {
                        navController.navigate(ProductRoutes.ProductOverview.route){
                            popUpTo(ProductRoutes.ProductOverview.route){
                                inclusive = true
                            }
                        }
                    },
                    modifier = Modifier
                        .padding(top = 2.dp, bottom = 16.dp)
                        .height(48.dp)
                        .fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(width = 1.dp, color = MedimartCustomColorsPalette.borderColorGrey),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.background,
                        contentColor = MaterialTheme.colorScheme.onBackground
                    )
                ) {
                    Text(
                        text = stringResource(R.string.continue_shopping)
                    )
                }
            }
        }
    }
}