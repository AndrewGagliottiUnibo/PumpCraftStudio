package com.pumpcraftstudio.ui.screens

import android.content.res.Configuration
import androidx.annotation.StringRes
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.theme.PumpCraftStudioTheme

//Dimensioni icona usata di fianco al saldo numerico dell'account
private val CoinSize = 26.dp

//Creo una enum locale per gestire le due tab Temi e Avatar
private enum class ShopTab (@StringRes val label: Int) {
    THEMES(R.string.shop_tab_themes),
    AVATAR(R.string.shop_tab_avatars)
}

//Pagina del negozio
@Composable
context(onBack: () -> Unit, onGoalsClick: () -> Unit)
fun StorePage(

) {

}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun StoreScreenPreview() {
    PumpCraftStudioTheme {
        Surface {
            StorePage(onBack = { }, onGoalsClick = { })
        }
    }
}