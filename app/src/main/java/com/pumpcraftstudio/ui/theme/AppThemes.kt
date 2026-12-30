package com.pumpcraftstudio.ui.theme

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.Color
import com.pumpcraftstudio.R
import com.pumpcraftstudio.data.Prices

enum class AppTheme(
    @StringRes val themeName: Int,
    val previewContainer: Color,
    val previewPrimary: Color,

    //Variante di tema: ne basta possederne una per sbloccare la card
    vararg val variants: StoreTheme
) {
    //Di seguito tutti i temi presenti nella applicazione, queste variabili aiutano a evitare
    //errori nel codice
    BASE(
        R.string.theme_base,
        LightPrimaryContainer,
        LightPrimary,
        StoreTheme.BASE_LIGHT,
        StoreTheme.BASE_DARK
    ),
    CRIMSON_RED(
        R.string.theme_crimson_red,
        CrimsonLightPrimaryContainer,
        CrimsonLightPrimary,
        StoreTheme.CRIMSON_RED_LIGHT,
        StoreTheme.CRIMSON_RED_DARK
    ),
    FOREST_GREEN(
        R.string.theme_forest_green,
        ForestLightPrimaryContainer,
        ForestLightPrimary,
        StoreTheme.FOREST_GREEN_LIGHT,
        StoreTheme.FOREST_GREEN_DARK
    ),

    //Temi solo in dark mode
    MIDNIGHT_PURPLE(
        R.string.theme_midnight_purple,
        MidnightPrimaryContainer,
        MidnightPrimary,
        StoreTheme.MIDNIGHT_PURPLE
    ),
    YELLOW_SUN(
        R.string.theme_yellow_sun, YellowSunPrimaryContainer,
        YellowSunPrimary,
        StoreTheme.YELLOW_SUN
    ),

    //Temi solo in light mode
    GREY_SHADE(
        R.string.theme_grey_shade,
        GreyShadePrimaryContainer,
        GreyShadePrimary,
        StoreTheme.GREY_SHADE
    ),
    BASIC_WHITE(
        R.string.theme_basic_white, BasicWhitePrimaryContainer,
        BasicWhitePrimary,
        StoreTheme.BASIC_WHITE
    )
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
    val price: Int = Prices.THEME
) {
    //Temi base gratuiti con variante light e dark
    BASE_LIGHT(
        R.string.mode_light,
        R.string.shop_theme_base,
        LightSurfaceContainerLow,
        LightSurface,
        LightPrimaryContainer,
        LightPrimary,
        price = Prices.FREE
    ),
    BASE_DARK(
        R.string.mode_dark,
        R.string.shop_theme_base,
        DarkSurfaceContainerLow,
        DarkSurface,
        DarkPrimaryContainer,
        DarkPrimary,
        price = Prices.FREE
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

//Stato del tema/avatar per l'utente: in uso, sbloccato, bloccato
enum class PreferenceState {
    IN_USE,
    UNLOCKED,
    LOCKED
}