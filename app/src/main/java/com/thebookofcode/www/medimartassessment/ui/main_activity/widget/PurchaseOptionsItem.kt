package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.thebookofcode.www.medimartassessment.data.PurchaseOption
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun PurchaseOptionItem(
    option: PurchaseOption,
    onItemClick: (PurchaseOption) -> Unit
) {
    Row(
        modifier = Modifier.height(75.dp)
            .clickable { onItemClick(option) }
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(16.dp),
                color = MedimartCustomColorsPalette.borderColorGrey
            )
            .padding(horizontal = 12.dp, vertical = 9.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(54.dp)
                .background(
                    color = MedimartCustomColorsPalette.primaryColor,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ){
            Icon(
                painter = painterResource(option.logoVector),
                contentDescription = option.name,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 16.dp).weight(1f)
        ) {
            Text(
                text = option.name,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = option.description,
                style = MaterialTheme.typography.bodySmall.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            )
        }

        Icon(
            painter = painterResource(R.drawable.ic_next),
            contentDescription = stringResource(R.string.next),
            tint = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
        )
    }
}