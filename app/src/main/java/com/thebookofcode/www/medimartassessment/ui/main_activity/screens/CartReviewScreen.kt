package com.thebookofcode.www.medimartassessment.ui.main_activity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.CartItem
import com.thebookofcode.www.medimartassessment.data.PurchaseDosage
import com.thebookofcode.www.medimartassessment.data._250mgPack
import com.thebookofcode.www.medimartassessment.data.amoxicillin
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.utils.capitalizeFirstChar
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product.ProductRoutes
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.AddOrRemoveUI
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.BackArrow
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.QuantityBox
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun CartReviewScreen(
    navController: NavController,
    viewModel: MainViewModel
) {

    var dosage by remember { mutableStateOf<PurchaseDosage?>(null) }
    val product by remember { mutableStateOf(amoxicillin) }
    var quantity by remember { mutableStateOf(1) }
    val maxQuality by remember { mutableStateOf(30) }
    val state by viewModel.state.collectAsState()
    LaunchedEffect(state.currentDosage) {
        dosage = state.currentDosage
    }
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
                text = stringResource(R.string.review_and_add_to_cart),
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
                        text = stringResource(R.string.product),
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                        )
                    )
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontWeight = FontWeight.Normal
                        )
                    )
                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.format),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = dosage?.format?.capitalizeFirstChar ?:"",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.dosage),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = dosage?.dosage?:"",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                    if (dosage?.isPack == true && dosage?.unitPerPack != null) {
                        Row(
                            modifier = Modifier.padding(top = 16.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.unit_per_pack),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                ),
                                modifier = Modifier.weight(1f)
                            )

                            Text(
                                text = "${dosage?.unitPerPack}",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MedimartCustomColorsPalette.cartNumberColor
                                )
                            )
                        }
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
                            text = stringResource(R.string.unit_price),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "${dosage?.currency} ${dosage?.priceString}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .padding(top = 32.dp)
                        .border(
                            width = 1.dp,
                            color = MedimartCustomColorsPalette.borderColorGrey,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(18.dp)
                ) {
                    Row {
                        Column {
                            Text(
                                text = stringResource(R.string.quantity),
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = stringResource(R.string.available, 30),
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                                )
                            )
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        AddOrRemoveUI(
                            quantity = quantity,
                            maxQuantity = maxQuality
                        ) { quantity = it }
                    }
                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        QuantityBox(
                            isSelected = quantity == 5,
                            quantity = 5
                        ) {
                            if (maxQuality >= it) {
                                quantity = it
                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        QuantityBox(
                            isSelected = quantity == 10,
                            quantity = 10
                        ) {
                            if (maxQuality >= it) {
                                quantity = it
                            }
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        QuantityBox(
                            isSelected = quantity == 20,
                            quantity = 20
                        ) {
                            if (maxQuality >= it) {
                                quantity = it
                            }
                        }
                    }
                }
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                        .wrapContentHeight()
                        .background(
                            color = MedimartCustomColorsPalette.primaryColor,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(16.dp)
                ) {
                    Row {
                        Text(
                            text = stringResource(R.string.subtotal),
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "${dosage?.currency} ${dosage?.price}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                    Row(
                        modifier = Modifier.padding(top = 16.dp)
                    ) {
                        Text(
                            text = "$quantity x ${dosage?.currency} ${dosage?.price}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                            ),
                            modifier = Modifier.weight(1f)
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
                                color = MedimartCustomColorsPalette.cartNumberColor
                            ),
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = "${dosage?.currency} ${(dosage?.price ?: 1.0) * quantity}",
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MedimartCustomColorsPalette.cartNumberColor
                            )
                        )
                    }

                }
            }
            item {
                Button(
                    onClick = {
                        if (dosage != null) {
                            viewModel.process(
                                MainIntent.AddToCart(
                                    CartItem(dosage!!, quantity)
                                )
                            )
                        }
                        navController.navigate(ProductRoutes.ShoppingCart.route)
                    },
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
                        text = stringResource(R.string.add_to_cart)
                    )
                }
            }
        }

    }
}

