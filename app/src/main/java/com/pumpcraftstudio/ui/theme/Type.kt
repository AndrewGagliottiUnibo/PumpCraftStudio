package com.pumpcraftstudio.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.pumpcraftstudio.R

//Font importati
//Usato soprattutto nei titoli
val PoppinsFont = FontFamily(
    Font(R.font.poppins_semibold, FontWeight.SemiBold)
)

//Usato per le card e per il testo normale
val InterFonts = FontFamily(
    Font(R.font.inter_semibold,
        FontWeight.SemiBold),
    Font(R.font.inter_regular,
        FontWeight.Normal),
    Font(R.font.inter_medium,
        FontWeight.Medium)
)

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )

)