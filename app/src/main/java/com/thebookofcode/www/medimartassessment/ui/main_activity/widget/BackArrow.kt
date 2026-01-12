package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette
import com.thebookofcode.www.medimartassessment.R

@Composable
fun BackArrow(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .background(
                color = MaterialTheme.colorScheme.background,
                shape = RoundedCornerShape(10.dp)
            )
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(10.dp),
                color = MedimartCustomColorsPalette.borderColorGrey
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_back),
            contentDescription = stringResource(R.string.back_arrow),
            tint = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(15.dp)
        )
    }
}