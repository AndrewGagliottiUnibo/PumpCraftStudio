package com.pumpcraftstudio.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.Spacing

//I bottoni più comuni dell'app hanno quasi tutte le stesse caratteristiche in comune - bottone
//tutto colorato pieno con testo bianco o opposto
@Composable
fun AppNormalButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int?,
    isEnabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(52.dp),
        enabled = isEnabled
    ) {
        //Rimando la specifica delle proprietà comuni ad un'altra funzione
        ButtonProperties(text, icon)
    }
}

////Login button per gli account in locale
//Button(
//onClick = { /* TODO Accesso con account locale */},
//modifier = Modifier
//.fillMaxWidth()
//.height(52.dp)
//) {
//    Text( "Accedi" )
//}


//Ogni bottone ha delle proprietà comuni
@Composable
private fun ButtonProperties(
    text: String,
    @DrawableRes icon: Int?,
    isColored: Boolean = false
) {
    if (icon != null) {
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = if (isColored) {
                Color.Unspecified
            }
            else {
                LocalContentColor.current
            },
            modifier = Modifier.size(20.dp)
        )

        Spacer(Modifier.width(Spacing.sm))
    }

    Text(text)
}