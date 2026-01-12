package com.thebookofcode.www.medimartassessment.ui.main_activity.screens

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.BackArrow
import com.thebookofcode.www.medimartassessment.R
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.thebookofcode.www.medimartassessment.data.amoxicillin
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product.ProductRoutes
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.PurchaseOptionItem


@Composable
fun ProductOverviewScreen(
    navController: NavController,
    viewModel: MainViewModel
) {
    val state by viewModel.state.collectAsState()
    var product by remember { mutableStateOf(amoxicillin) }
    LaunchedEffect(state.currentProduct) {
        product = state.currentProduct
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
            BackArrow { }
            Spacer(modifier = Modifier.width(10.dp))
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = stringResource(R.string.logo),
                modifier = Modifier.size(38.dp)
            )
            Column(
                modifier = Modifier.padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = product.pharmacy.uppercase(),
                    style = MaterialTheme.typography.headlineMedium
                )
                Row {
                    Text(
                        text = stringResource(R.string.visit_pharmacy),
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = MaterialTheme.colorScheme.onBackground.copy(0.5f)
                        )
                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_arrow_forward),
                        contentDescription = stringResource(R.string.visit_pharmacy),
                        modifier = Modifier.padding(horizontal = 2.dp),//.size(14.dp),
                        tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 135.dp),
            contentPadding = PaddingValues(
                bottom = 120.dp
            )
        ) {
            item {
                Image(
                    painter = painterResource(R.drawable.product_image),
                    contentDescription = stringResource(R.string.product_image),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp)
                        .clip(RoundedCornerShape(10.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier.height(45.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = product.category,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = MaterialTheme.colorScheme.onBackground.copy(0.5f)
                        )
                    )
                }
            }
            item {
                Box(
                    modifier = Modifier.height(45.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.headlineLarge
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(R.drawable.product_description),
                        contentDescription = product.description,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.width(16.dp))

                    Text(
                        text = product.description,
                        style = MaterialTheme.typography.titleMedium
                    )

                }
            }

            item {
                Box(
                    modifier = Modifier.height(38.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.how_would_you_like_to_buy),
                        style = MaterialTheme.typography.headlineSmall
                    )
                }

            }

            items(product.purchaseOptions) {
                Box(modifier = Modifier.padding(bottom = 16.dp)) {
                    PurchaseOptionItem(it) {
                        if (it.dosages.size == 1) {
                            viewModel.process(MainIntent.SelectDosage(it.dosages.first()))
                            navController.navigate(ProductRoutes.CartReview.route)
                        }
                        if (it.dosages.size > 1) {
                            viewModel.process(MainIntent.SelectPurchaseOption(it))
                            navController.navigate(ProductRoutes.ProductPurchase.route)
                        }
                    }
                }
            }
        }
    }
}