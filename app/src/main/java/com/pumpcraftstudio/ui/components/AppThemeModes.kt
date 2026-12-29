package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.BorderSizes
import com.pumpcraftstudio.ui.structure.Spacing
import com.pumpcraftstudio.ui.theme.DarkOutlineVariant
import com.pumpcraftstudio.ui.theme.DarkPrimary
import com.pumpcraftstudio.ui.theme.DarkSurface
import com.pumpcraftstudio.ui.theme.LightOutlineVariant
import com.pumpcraftstudio.ui.theme.LightPrimary
import com.pumpcraftstudio.ui.theme.LightSurface
import com.pumpcraftstudio.ui.theme.PreferenceState

//Misure comuni della card delle modalità, sono considerate costanti di Compose, quindi si possono
//scrivere in maiuscolo oppure in Pascal Case.
private val OptionPadding = 10.dp
private val PreviewHeight = 64.dp
private val PreviewLineTop = 10.dp
private val PreviewLineGap = 5.dp
private val PreviewLineHeight = 7.dp
private val PreviewLineRadius = 4.dp

//Larghezza delle righe dell'anteprima delle modalità dei temi
private val PreviewLinesWidth = listOf(29.dp, 36.dp, 18.dp)

//Misure della card Opzione Tema
private val ThemeCardGap = 6.dp
private val ThemeCardDotSize = 22.dp
private val ThemeCardLockSize = 12.dp

//Altezza della riga di stato
private val ThemeStateHeight = 16.dp

//Modificatore di chiarezza per i temi che sono ancora bloccati
private const val LockedThemeAlphaModifier = 0.75f

//Scelta della modalità del sistema
@Composable
fun AModeOption(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    //FF - Light mode, VV - Dark Mode, FV - Sistema
    isLeftDark: Boolean = false,
    isRightDark: Boolean = false
) {
    //Card di scelta della modalità di tema, con stile che varia a seconda che questa sia attiva
    Column(
        modifier = modifier
            .clip(MaterialTheme.shapes.large)
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .border(
                //Se una card è selezionata, allora risulterà in rilievo...
                width = if (isSelected) {
                    BorderSizes.selected
                } else {
                    BorderSizes.normal
                },
                //...e colorata diversamente, più accesa grazie al colore principale dell'app
                color = if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = MaterialTheme.shapes.large
            )
            //La card è selezionabile in tutta la sua grandezza, quindi in tutto il suo contenuto
            //é interattiva
            .selectable(
                selected = isSelected,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(OptionPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {

        //Anteprima del tema mostrata come sequenza di righe stilizzate
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(PreviewHeight)
                .clip(MaterialTheme.shapes.medium)
                .border(
                    width = BorderSizes.normal,
                    color = MaterialTheme.colorScheme.outlineVariant,
                    shape = MaterialTheme.shapes.medium
                )
        ) {
            //Metà del testo a sinistra
            HalfPreview(
                isDark = isLeftDark,
                startPadding = Spacing.sm,
                endPadding = Spacing.xs,
                modifier = Modifier.weight(1f)
            )

            //Metà del testo a destra
            HalfPreview(
                isDark = isRightDark,
                startPadding = Spacing.xs,
                endPadding = Spacing.sm,
                modifier = Modifier.weight(1f)
            )
        }

        //Nome della rispettiva modalità
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

//La card di un tema composta da due pallini con dei colori principali, nome, descrizione e stato
//I temi bloccati devono essere più trasparenti degli altri
@Composable
fun AThemeOption(
    name: String,
    containerColor: Color,
    primaryColor: Color,
    state: PreferenceState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isUsed = state == PreferenceState.IN_USE
    val isLocked = state == PreferenceState.LOCKED

    //Creazione della card
    Column(
        modifier = modifier
            //Se è sbloccata o meno, la card ha una opacità diversa
            .alpha(
                if (isLocked) {
                    LockedThemeAlphaModifier
                } else {
                    1f
                }
            )
            .clip(MaterialTheme.shapes.medium)
            .border(
                width = if (isUsed) {
                    BorderSizes.selected
                } else {
                    BorderSizes.normal
                },
                color = if (isUsed) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.outlineVariant
                },
                shape = MaterialTheme.shapes.medium
            )
            .selectable(
                selected = isUsed,
                //Un tema bloccato non è selezionabile e deve essere sbloccato nel negozio
                enabled = !isLocked,
                onClick = onClick,
                role = Role.RadioButton
            )
            .padding(OptionPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(ThemeCardGap)
    ) {

        //Anteprima del tema, i due colori principali che lo contraddistinguono ne danno l'anteprima
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {

            //Colore secondario dei container
            Box(Modifier
                .size(ThemeCardDotSize)
                .background(containerColor, CircleShape))

            //Colore principale del tema
            Box(Modifier
                .size(ThemeCardDotSize)
                .background(primaryColor, CircleShape))
        }

        //Nome del tema
        Text(
            text = name,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )

        //Rappresentazione diversa in base allo stato del tema
        Box(
            modifier = Modifier.height(ThemeStateHeight),
            contentAlignment = Alignment.Center
        ) {
            when (state) {
                //Stato del tema: in uso, contornato da un colore diverso dalle altre card
                PreferenceState.IN_USE -> Text(
                    text = stringResource(R.string.theme_in_use),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                //Stato del tema: sbloccato contrassegnato dalla keyword "Disponibile"
                PreferenceState.UNLOCKED -> Text(
                    text = stringResource(R.string.theme_unlocked),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                //Stato del tema: bloccato, simbolo del lucchetto per informazione aggiuntiva
                PreferenceState.LOCKED -> Icon(
                    painter = painterResource(R.drawable.ic_lock),
                    contentDescription = stringResource(R.string.theme_locked),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(ThemeCardLockSize)
                )
            }
        }
    }
}

//Funzione composable che gestisce e crea una metà della anteprima del testo e dei colori presenti
//nella card di scelta della modalità
@Composable
private fun HalfPreview(
    isDark: Boolean,
    startPadding: Dp,
    endPadding: Dp,
    modifier: Modifier = Modifier
) {
    val surface = if (isDark) {
        DarkSurface
    } else {
        LightSurface
    }
    val primaryPreviewColor = if (isDark) {
        DarkPrimary
    } else {
        LightPrimary
    }
    val linePreviewColor = if (isDark) {
        DarkOutlineVariant
    } else {
        LightOutlineVariant
    }

    //Sezione dimostrativa dei colori del tema
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(color = surface)
            .padding(
                start = startPadding,
                end = endPadding,
                top = PreviewLineTop
            ),
        verticalArrangement = Arrangement.spacedBy(PreviewLineGap)
    ) {
        //Dimostrazioni dei colori della modalità del tema, la prima è ben in risalto, le altre sono
        //grigie o comunque più scure
        PreviewLinesWidth.forEachIndexed { index, width ->
            Box(
                Modifier
                    .size(width = width, height = PreviewLineHeight)
                    .background(
                        color = if (index == 0) {
                            primaryPreviewColor
                        } else {
                            linePreviewColor
                        },
                        shape = RoundedCornerShape(PreviewLineRadius)
                    )
            )
        }
    }
}