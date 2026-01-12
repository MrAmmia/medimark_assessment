package com.thebookofcode.www.medimartassessment.ui.main_activity.widget

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.thebookofcode.www.medimartassessment.ui.theme.MedimartCustomColorsPalette

@Composable
fun AddOrRemoveUI(
    quantity: Int,
    maxQuantity: Int,
    onQuantityChange: (Int) -> Unit
) {
    var mutableQuantity by remember { mutableStateOf(quantity) }
    LaunchedEffect(quantity) {
        mutableQuantity = quantity
    }
    Row(
        modifier = Modifier
            .width(150.dp)
            .height(24.dp)
    ) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.onBackground.copy(
                        alpha = 0.15f
                    ),
                    shape = CircleShape
                )
                .clickable {
                    if (mutableQuantity > 1) {
                        mutableQuantity--
                        onQuantityChange(mutableQuantity)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "-",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(
                        alpha = if (mutableQuantity <= 1) 0.5f else 1f
                    )
                )

            )
        }
        BasicTextField(
            value = "$mutableQuantity",
            onValueChange = { newValue ->
                if (newValue.all { it.isDigit() }) {
                    if (newValue.isEmpty()) {
                        mutableQuantity = 1
                        onQuantityChange(mutableQuantity)
                    } else {
                        if (newValue.toInt() < maxQuantity) {
                            mutableQuantity = newValue.toInt()
                            onQuantityChange(mutableQuantity)
                        } else {
                            mutableQuantity = maxQuantity
                            onQuantityChange(mutableQuantity)
                        }
                    }
                }
            },
            textStyle = TextStyle(
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            ),
            decorationBox = { innerTextField ->
                Box(
                    contentAlignment = Alignment.Center, // Vertical and Horizontal centering
                    modifier = Modifier.fillMaxSize()
                ) {
                    innerTextField()
                }
            },
            modifier = Modifier
                .height(24.dp)
                .weight(1f)
        )

        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.onBackground.copy(
                        alpha = 0.15f
                    ),
                    shape = CircleShape
                )
                .clickable {
                    if (mutableQuantity < maxQuantity) {
                        mutableQuantity++
                        onQuantityChange(mutableQuantity)
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "+",
                style = MaterialTheme.typography.bodyMedium.copy(
                    color = MaterialTheme.colorScheme.onBackground.copy(
                        alpha = if (mutableQuantity == maxQuantity) 0.5f else 1f
                    )
                )

            )
        }
    }
}

@Composable
fun QuantityBox(
    isSelected: Boolean,
    quantity: Int,
    onClick: (Int) -> Unit
) {
    val selectedModifier = Modifier
        .height(30.dp)
        .width(72.dp)
        .clickable { onClick(quantity) }
        .background(
            color = MedimartCustomColorsPalette.primaryColor.copy(alpha = 0.15f),
            shape = RoundedCornerShape(5.dp)
        )
        .border(
            width = 1.dp,
            color = MedimartCustomColorsPalette.primaryColor,
            shape = RoundedCornerShape(5.dp)
        )
    val unSelectedModifier = Modifier
        .height(30.dp)
        .width(72.dp)
        .clickable { onClick(quantity) }
        .background(
            color = Color.Black.copy(0.15f),
            shape = RoundedCornerShape(5.dp)
        )
    Box(
        modifier = if (isSelected) selectedModifier else unSelectedModifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$quantity",
            style = MaterialTheme.typography.titleMedium.copy(
                color = if (isSelected) MedimartCustomColorsPalette.primaryColor else MaterialTheme.colorScheme.onSurface
            )
        )
    }
}
