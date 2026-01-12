package com.thebookofcode.www.medimartassessment.ui.main_activity.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.PurchaseOption
import com.thebookofcode.www.medimartassessment.data.amoxicillin
import com.thebookofcode.www.medimartassessment.data.pack
import com.thebookofcode.www.medimartassessment.logic.state.MainIntent
import com.thebookofcode.www.medimartassessment.logic.utils.capitalizeFirstChar
import com.thebookofcode.www.medimartassessment.logic.viewmodel.MainViewModel
import com.thebookofcode.www.medimartassessment.ui.main_activity.navigation.product.ProductRoutes
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.BackArrow
import com.thebookofcode.www.medimartassessment.ui.main_activity.widget.PurchaseOptionDosageItem
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun ProductPurchaseScreen(
    navController: NavController,
    viewModel: MainViewModel
) {
    val state by viewModel.state.collectAsState()
    var purchaseOption by remember { mutableStateOf<PurchaseOption?>(null) }
    LaunchedEffect(state.currentPurchaseOption) {
        if (state.currentPurchaseOption == null) {
            println("No purchase option selected")
            navController.popBackStack()
        }
        purchaseOption = state.currentPurchaseOption
    }
    val product by remember { mutableStateOf(amoxicillin) }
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
                text = stringResource(R.string.select_, purchaseOption?.format?.capitalizeFirstChar ?:""),
                style = MaterialTheme.typography.titleLarge
            )
        }
        Column(
            modifier = Modifier
                .padding(top = 145.dp)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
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
            }

            Box(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .height(38.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.choose_dosage),
                    style = MaterialTheme.typography.headlineSmall
                )
            }

            if (purchaseOption != null && purchaseOption!!.dosages.isNotEmpty()) {
                for (dosage in purchaseOption!!.dosages) {
                    Box(
                        modifier = Modifier
                            .padding(bottom = 16.dp)
                            .clickable {
                                viewModel.process(MainIntent.SelectDosage(dosage))
                                navController.navigate(ProductRoutes.CartReview.route)
                            }
                    ) { PurchaseOptionDosageItem(dosage) }
                }
            }
        }
    }
}