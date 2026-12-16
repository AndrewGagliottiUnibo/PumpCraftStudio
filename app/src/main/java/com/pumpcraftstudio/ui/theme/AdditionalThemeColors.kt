package com.pumpcraftstudio.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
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
//
//


//Inizializzo solo la nuova versione dei colori, la tipografia gia' esiste
//https://developer.android.com/develop/ui/compose/designsystems/custom?hl=it
val LocalSpecialColors = staticCompositionLocalOf { LightSpecialColours }

//Aggiungo i nuovi colori a Material con una proprietà estesa: sostanzialmente creo una variabile
//che posso richiamare quando mi serve e la aggiungo ad un oggetto non mio
val MaterialTheme.additionalThemeColors: AdditionalThemeColors
    @Composable
    get() = LocalSpecialColors.current