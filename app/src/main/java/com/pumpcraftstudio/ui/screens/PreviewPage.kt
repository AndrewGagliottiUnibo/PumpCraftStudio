package com.pumpcraftstudio.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.pumpcraftstudio.R
import com.pumpcraftstudio.ui.components.ATextButton
import com.pumpcraftstudio.ui.components.ATextField
import com.pumpcraftstudio.ui.structure.Spacing

//Pagina del tutorial dell'app in cui si mostrano le funzioni e le caratteristiche principali
@Composable
fun PreviewPage(
    onFinish: () -> Unit,
    modifier: Modifier = Modifier
 ) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                start = Spacing.xxl,
                end = Spacing.xxl,
                top = Spacing.lg,
                bottom = Spacing.uxl
            ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xxl)
    ) {
        //Pulsante salta: dx in alto che porta direttamente al login
        ATextButton(
            text = stringResource(R.string.tutorial_skip),
            onClick = onFinish,
            modifier = Modifier.align(Alignment.End)
        )

    }
}