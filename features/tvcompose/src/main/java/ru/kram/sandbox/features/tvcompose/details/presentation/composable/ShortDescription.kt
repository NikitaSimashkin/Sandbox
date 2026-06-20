package ru.kram.sandbox.features.tvcompose.details.presentation.composable

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.tv.material3.Text
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.Colors
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.Typography

@Composable
fun ShortDescription(
    text: String,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier.fillMaxWidth(),
        style = Typography.bodyMedium,
        color = Colors.textPrimary,
    )
}