package com.pumpcraftstudio.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pumpcraftstudio.ui.structure.Spacing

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