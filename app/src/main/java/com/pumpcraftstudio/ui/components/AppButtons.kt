package com.pumpcraftstudio.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.IconSizes
import com.pumpcraftstudio.ui.structure.Spacing

//Altezza dei pulsanti
private val ButtonHeight = 52.dp

//Area di tocco minima per i bottoni testuali
private val TextButtonMinHeight = 44.dp

//I bottoni più comuni dell'app hanno quasi tutte le stesse caratteristiche in comune - bottone
//tutto colorato pieno con testo bianco o opposto
@Composable
fun AFilledButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
    isEnabled: Boolean = true
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(ButtonHeight),
        //Controlla se è interagibile o meno
        enabled = isEnabled
    ) {
        //Rimando la specifica delle proprietà comuni a un'altra funzione
        ButtonProperties(text, icon)
    }
}

//Alcuni bottoni risaltano azioni secondarie oppure sono speciali perché hanno icone diverse, quindi
//li gestisco a parte con il proprio stile
@Composable
fun AOutlinedButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null,
    isEnabled: Boolean = true,
    isColored: Boolean = false,

    //Azioni pericolose richiedono bordo e testo rossi
    isDangerous: Boolean = false
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(ButtonHeight),
        //Controlla se è interattivo o meno
        enabled = isEnabled,

        //Override delle caratteristiche che material da alle icone su testo e bordo
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = if(isDangerous) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        ),
        border = BorderStroke(
            BorderSizes.normal,
            if(isDangerous) {
                MaterialTheme.colorScheme.error
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        )
    ) {
        //Rimando la specifica delle proprietà comuni a un'altra funzione
        ButtonProperties(text, icon, isColored)
    }
}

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
            } else {
                LocalContentColor.current
            },
            modifier = Modifier.size(IconSizes.small)
        )

        Spacer(Modifier.width(Spacing.sm))
    }

    Text(text)
}

//I bottoni testuali si possono accorpare per le loro caratteristiche comuni.
//I text button sono bottoni testuali che portano avanti la navigazione nella app e risolvono
//problemi all'utente
@Composable
fun ATextButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int? = null
) {
    TextButton(
        onClick = onClick,
        //Dichiaro un minimo per l'area di interazione, cercando di limitarla al testo stesso
        modifier = modifier.heightIn(TextButtonMinHeight),
        contentPadding = PaddingValues(horizontal = Spacing.sm)
    ) {
        //Adattamento per possibilità di inserire link testuali usando anche solo immagini
        ButtonProperties(text, icon)
    }
}

//I linked button sono bottoni testuali che portano avanti la navigazione, ma in questo caso
//risolvono problemi o forniscono istruzioni
@Composable
fun ALinkedTextButton(
    text: String,
    link: String,
    linkClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        TextButton(
            onClick = linkClick,
            //stesso concetto, restringo al massimo l'area di click in modo che combaci con il testo
            contentPadding = PaddingValues(horizontal = Spacing.xs)
        ) {
            Text(
                text = link,
                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
            )
        }
    }
}
