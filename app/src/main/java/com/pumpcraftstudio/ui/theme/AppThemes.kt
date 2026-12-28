package com.pumpcraftstudio.ui.theme

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.pumpcraftstudio.R

private const val ThemePrice = 2500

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
    BASIC_WHITE(R.string.theme_basic_white, Color(0xFFF2F2F2), Color(0xFF13294B))
}

//Temi in vendita nel negozio, con varianti dei colori separati fra loro
enum class StoreTheme(
    @StringRes val themeName: Int,
    @StringRes val variant: Int,
    //Colori della card in anteprima
    val previewBackground: Color,
    val previewSurface: Color,
    val previewContainer: Color,
    val previewPrimary: Color,
    val price: Int = ThemePrice
) {
    //Temi base gratuiti con variante light e dark
    BASE_LIGHT(
        R.string.mode_light,
        R.string.shop_theme_base,
        LightSurfaceContainerLow,
        LightSurface,
        LightPrimaryContainer,
        LightPrimary,
        price = 0
    ),
    BASE_DARK(
        R.string.mode_dark,
        R.string.shop_theme_base,
        DarkSurfaceContainerLow,
        DarkSurface,
        DarkPrimaryContainer,
        DarkPrimary,
        price = 0
    ),


    //Temi con variante light e dark
    CRIMSON_RED_LIGHT(
        R.string.theme_crimson_red,
        R.string.mode_light,
        CrimsonLightSurfaceContainerLow,
        CrimsonLightSurface,
        CrimsonLightPrimaryContainer,
        CrimsonLightPrimary,
    ),
    CRIMSON_RED_DARK(
        R.string.theme_crimson_red,
        R.string.mode_dark,
        CrimsonDarkSurfaceContainerLow,
        CrimsonDarkSurface,
        CrimsonDarkPrimaryContainer,
        CrimsonDarkPrimary,
    ),

    FOREST_GREEN_LIGHT(
        R.string.theme_forest_green,
        R.string.mode_light,
        ForestLightSurfaceContainerLow,
        ForestLightSurface,
        ForestLightPrimaryContainer,
        ForestLightPrimary,
    ),
    FOREST_GREEN_DARK(
        R.string.theme_forest_green,
        R.string.mode_dark,
        ForestDarkSurfaceContainerLow,
        ForestDarkSurface,
        ForestDarkPrimaryContainer,
        ForestDarkPrimary,
    ),


    //Temi solo in dark mode
    MIDNIGHT_PURPLE(
        R.string.shop_midnight_purple,
        R.string.shop_only_dark,
        MidnightSurfaceContainerLow,
        MidnightSurface,
        MidnightPrimaryContainer,
        MidnightPrimary,
    ),

    YELLOW_SUN(
        R.string.shop_yellow_sun,
        R.string.shop_only_dark,
        YellowSunSurfaceContainerLow,
        YellowSunSurface,
        YellowSunPrimaryContainer,
        YellowSunPrimary,
    ),


    //Temi solo in light mode
    GREY_SHADE(
        R.string.shop_grey_shade,
        R.string.shop_only_light,
        GreyShadeSurfaceContainerLow,
        GreyShadeSurface,
        GreyShadePrimaryContainer,
        GreyShadePrimary,
    ),
    BASIC_WHITE(
        R.string.shop_basic_white,
        R.string.shop_only_light,
        BasicWhiteSurfaceContainerLow,
        BasicWhiteSurface,
        BasicWhitePrimaryContainer,
        BasicWhitePrimary,
    )
}

//Stato del tema per l'utente: in uso, sbloccato, bloccato
enum class ThemeState {
    IN_USE,
    UNLOCKED,
    LOCKED
}