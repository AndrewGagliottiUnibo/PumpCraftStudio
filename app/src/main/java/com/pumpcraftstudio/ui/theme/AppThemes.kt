package com.pumpcraftstudio.ui.theme

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.pumpcraftstudio.R

enum class AppTheme(
    @StringRes val themeName: Int,
    val previewContainer: Color,
    val previewPrimary: Color
) {
    //Di seguito tutti i temi presenti nella applicazione, queste variabili aiutano a evitare
    //errori nel codice
    BASE(R.string.theme_base, Color(0xFFE9E1FB), Color(0xFF34197A)),
    CRIMSON_RED(R.string.theme_crimson_red, Color(0xFFFEDAD7), Color(0xFF930021)),
    FOREST_GREEN(R.string.theme_forest_green, Color(0xFFAFF3B6), Color(0xFF0A5221)),

    //Temi solo in dark mode
    MIDNIGHT_PURPLE(R.string.theme_midnight_purple, Color(0xFF3600BD), Color(0xFFC69EFE)),
    YELLOW_SUN(R.string.theme_yellow_sun, Color(0xFF584400), Color(0xFFF1C101)),

    //Temi solo in light mode
    GREY_SHADE(R.string.theme_grey_shade, Color(0xFFDBE2F5), Color(0xFF404756)),
    BASIC_WHITE(R.string.theme_basic_white, Color(0xFFF2F2F2), Color(0xFF13294B)),
}

//Stato del tema per l'utente: in uso, sbloccato, blocccato
enum class ThemeState {
    IN_USE,
    UNLOCKED,
    LOCKED
}