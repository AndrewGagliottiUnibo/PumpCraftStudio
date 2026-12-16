package com.pumpcraftstudio.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

//Questi colori sono quelli di alcuni ruoli speciali che non sono contenuti nei ruoli predefiniti da
//colorScheme di Material 3.
@Immutable
data class AdditionalThemeColors(
    val successContainer: Color,
    val onSuccessContainer: Color,
    val calorie: Color,
    val track: Color
)

//Oggetti colori da inserire poi nel rispettivo tema
val LightSpecialColours = AdditionalThemeColors(
    successContainer = LightSuccessContainer,
    onSuccessContainer = LightOnSuccessContainer,
    calorie = LightCalorie,
    track = LightTrack
)

val DarkSpecialColours = AdditionalThemeColors(
    successContainer = DarkSuccessContainer,
    onSuccessContainer = DarkOnSuccessContainer,
    calorie = DarkCalorie,
    track = DarkTrack
)

//Altri a seguire