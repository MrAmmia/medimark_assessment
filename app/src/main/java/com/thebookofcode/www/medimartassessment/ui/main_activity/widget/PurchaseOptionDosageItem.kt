package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.thebookofcode.www.medimartassessment.R
import com.thebookofcode.www.medimartassessment.data.PurchaseDosage
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun PurchaseOptionDosageItem(
    dosage: PurchaseDosage
) {
    Column (
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                color = MedimartCustomColorsPalette.borderColorGrey,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(18.dp)
    ){
        Row {
            Text(
                text = dosage.dosageName,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )

            Text(
                text = "${dosage.currency} ${dosage.price}",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MedimartCustomColorsPalette.primaryColor
                )
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row {
            Text(
                text = dosage.dosageDescription,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                ),
                modifier = Modifier.weight(1f)
            )
            Icon(
                painter = painterResource(R.drawable.ic_next),
                contentDescription = stringResource(R.string.next),
                tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                modifier = Modifier.padding(horizontal = 4.dp).size(14.dp)
            )
        }
    }
}