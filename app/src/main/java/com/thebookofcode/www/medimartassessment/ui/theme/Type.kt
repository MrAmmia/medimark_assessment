package com.thebookofcode.www.medimartassessment.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.thebookofcode.www.medimartassessment.R

// Set of Material typography styles to start with
val Poppins = FontFamily(
    Font(R.font.poppins_regular, FontWeight.Normal),
    Font(R.font.poppins_bold, FontWeight.Bold),
    Font(R.font.poppins_semi_bold, FontWeight.SemiBold),
    Font(R.font.poppins_extra_light, FontWeight.ExtraLight),
    Font(R.font.poppins_medium, FontWeight.Medium)
)

// Set of Material typography styles to start with
val Typography: Typography
    @Composable
    get() = Typography(

        // 1️⃣ Regular 12px — line-height 125%
        bodySmall = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal, // 400
            fontSize = 12.sp,
            lineHeight = 15.sp, // 12 * 1.25
            letterSpacing = 0.sp
        ),

        // 2️⃣ Medium 20px — uppercase handled in Text()
        headlineMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium, // 500
            fontSize = 20.sp,
            lineHeight = 45.sp,
            letterSpacing = 0.sp
        ),
        headlineLarge = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium, // 500
            fontSize = 24.sp,
            lineHeight = 45.sp,
            letterSpacing = 0.sp
        ),

        // 3️⃣ Medium 12px
        titleMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Medium, // 500
            fontSize = 12.sp,
            lineHeight = 45.sp,
            letterSpacing = 0.sp
        ),

        // 4️⃣ Regular 20px
        headlineSmall = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal, // 400
            fontSize = 20.sp,
            lineHeight = 38.sp,
            letterSpacing = 0.sp
        ),

        // 5️⃣ Regular 14px — line-height 100%
        bodyMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.Normal, // 400
            fontSize = 14.sp,
            lineHeight = 14.sp,
            letterSpacing = 0.sp
        ),

        // 6️⃣ ExtraLight 14px
        labelMedium = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.ExtraLight, // ExtraLight
            fontSize = 14.sp,
            lineHeight = 14.sp,
            letterSpacing = 0.sp
        ),

        // 7️⃣ SemiBold 10px — center handled in Text()
        labelSmall = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold, // 600
            fontSize = 10.sp,
            lineHeight = 12.5.sp, // 10 * 1.25
            letterSpacing = 0.sp
        ),

        titleLarge = TextStyle(
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold, // 600
            fontSize = 24.sp,
            lineHeight = 38.5.sp,
            letterSpacing = 0.sp
        )
    )
