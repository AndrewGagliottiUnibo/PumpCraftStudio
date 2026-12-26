package com.pumpcraftstudio.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withLink
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.structure.Spacing

//Misure dell'intestazione
private val LogoBoxSize = 88.dp
private val LogoIconSize = 52.dp
//Misure della foto profilo
private val ProfilePhotoSize = 96.dp
private val ProfileIconSize = 40.dp

//Alcune pagine presentano una intestazione principale che ha quasi sempre la stessa struttura
@Composable
fun AHeader(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    hasDivider: Boolean = false
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.lg)
    ) {
        //Box del logo dell'app, per ricreare l'effetto icona sospesa
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(LogoBoxSize)
                .background(
                    color = MaterialTheme.colorScheme.primary,
                    shape = MaterialTheme.shapes.extraLarge
                )
        ) {
            //Logo dell'app, per il momento a icona, valutare poi una immagine
            Icon(
                painter = painterResource(R.drawable.ic_logo),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(LogoIconSize)
            )
        }

        //Seguono i testi principali
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )

        //Divider per stile grafico, da valutare se spostare fuori dalla Column per
        //uno spaziamento maggiore
        if (hasDivider) {
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )
        }
    }
}

//DRY: creo una fun per caricare e gestire lo stile del testo della sezione legale
@Composable
fun ALegalText(
    onTermsClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    //Definisco uno stile solo dei link solo perché si tratta di una informativa a parte e
    //di testo che non ha a che fare con l'app, ma si tratta di informazioni legali
    val linkStyles = TextLinkStyles(
        style = SpanStyle(
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.SemiBold
        )
    )

    Text(
        text = buildAnnotatedString {
            append(stringResource(R.string.registration_terms_start))
            withLink(
                LinkAnnotation.Clickable(tag = "terms", styles = linkStyles) {
                    onTermsClick()
                }
            ) {
                append(stringResource(R.string.registration_terms_link))
            }
            append(stringResource(R.string.registration_terms_middle))
            withLink(
                LinkAnnotation.Clickable(tag = "privacy", styles = linkStyles) {
                    onPrivacyClick()
                }
            ) {
                append(stringResource(R.string.registration_privacy_link))
            }
        },
        //Stile del testo ma non dei link testuali
        modifier = modifier,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
    )
}

//DRY: creo una fun per la rappresentazione della foto profilo
@Composable
fun AProfilePhoto(
    onAddPhoto: () -> Unit,
    modifier: Modifier = Modifier
) {
    //Sezione foto profilo, gestione aggiunta foto da galleria o scattata
    //sul momento
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        //Icona di aggiunta foto profilo
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(ProfilePhotoSize)
                .background(
                    color = MaterialTheme.colorScheme.surfaceContainerHighest,
                    shape = CircleShape
                )
        ) {
            //L'icona andrà poi a sostituirsi facoltativamente alla immagine
            Icon(
                painter = painterResource(R.drawable.ic_user),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(ProfileIconSize)
            )
        }

        //Bottone per aggiunta foto
        ATextButton(
            text = stringResource(R.string.registration_add_photo),
            onClick = onAddPhoto,
            icon = R.drawable.ic_camera
        )
    }
}

//DRY un po' tirato: creo una fun per cambiare lo stile dei testi
@Composable
fun ASectionTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = modifier
    )
}