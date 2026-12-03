package com.example.appregistos.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItemDefaults.containerColor
import androidx.compose.material3.ListItemDefaults.contentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.appregistos.ui.theme.Emocion
import com.example.appregistos.ui.theme.TextoSobreAmbicion
import com.example.appregistos.ui.theme.TextoSobreEmocion

@Composable
fun FloatButton(
    icon: ImageVector,
    contentDescription: String? = null,
    containerColor: Color = Emocion,
    contentColor: Color = TextoSobreEmocion,
    onClick: () -> Unit
) {
    FloatingActionButton(
        onClick = onClick,
        containerColor = containerColor,
        contentColor = contentColor
    ) {
        Icon(
            imageVector = icon,
            contentDescription = contentDescription
        )
    }
}

@Composable
fun MainIconButton(
    icon: ImageVector,
    tint: Color = TextoSobreAmbicion,
    onClick: () -> Unit
) {
    IconButton(onClick = onClick) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint
        )
    }
}