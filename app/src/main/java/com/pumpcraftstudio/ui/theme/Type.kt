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

//Sovrascrizione dei font base che sono usati nelle app
val Typography = Typography(
     //Testo dei titoli delle sezioni
    titleLarge = TextStyle(
        fontFamily = PoppinsFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 20.sp,
        lineHeight = 28.sp,
    ),

    //Testo dei titoli delle card
    titleMedium = TextStyle(
        fontFamily = PoppinsFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 17.sp,
        lineHeight = 24.sp,
    ),

    //Testo dei titoli dei paragrafi
    titleSmall = TextStyle(
        fontFamily = InterFonts,
        fontWeight = FontWeight.SemiBold,
        fontSize = 15.sp,
        lineHeight = 20.sp,
    ),



    //Testo dei numeri grandi
    headlineLarge = TextStyle(
        fontFamily = PoppinsFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
    ),

    //Testo dei titoli delle schermate
    headlineMedium = TextStyle(
        fontFamily = PoppinsFont,
        fontWeight = FontWeight.SemiBold,
        fontSize = 26.sp,
        lineHeight = 24.sp,
    ),
)