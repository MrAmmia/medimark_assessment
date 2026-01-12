package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.CartItem
import com.thebookofcode.www.medimartassessment.logic.utils.capitalizeFirstChar
import com.thebookofcode.www.medimartassessment.ui.theme.DeleteRed
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun CartListItem(
    productName: String,
    cartItem: CartItem,
    onRemoveClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                color = MedimartCustomColorsPalette.borderColorGrey,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = productName,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )

            Button(
                onClick = {onRemoveClick()},
                modifier = Modifier
                    .height(25.dp)
                    .wrapContentWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = DeleteRed.copy(alpha = 0.15f),
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Row (
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Icon(
                        painter = painterResource(R.drawable.ic_delete),
                        tint = DeleteRed,
                        contentDescription = stringResource(R.string.remove),
                        modifier = Modifier.size(8.dp,10.dp)
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Text(
                        text = stringResource(R.string.remove),
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = DeleteRed
                        )
                    )
                }
            }
        }

        Row(
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(
                text = cartItem.product.format,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                ),
                modifier = Modifier.width(100.dp)
            )

            Text(
                text = cartItem.product.dosage,
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MedimartCustomColorsPalette.cartNumberColor
                )
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = cartItem.product.dosageDescription,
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
            modifier = Modifier.padding(top = 8.dp)
        ) {
            Text(
                text = stringResource(R.string.qty, cartItem.quantity),
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                ),
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "${cartItem.product.currency} ${cartItem.product.price * cartItem.quantity}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MedimartCustomColorsPalette.cartNumberColor
                )
            )
        }
    }
}