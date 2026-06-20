package ru.kram.sandbox.features.tvcompose.details.presentation.composable

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Icon
import androidx.tv.material3.Text
import ru.kram.sandbox.features.tvcompose.R
import ru.kram.sandbox.features.tvcompose.details.presentation.model.GptSummaryItem
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.CardDetailsTheme
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.Colors
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.Typography

@Composable
fun GptSummary(
    gptSummaryItem: GptSummaryItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
    ) {
        val featherHeight = 72.dp
        val featherWidth = 48.dp
        Image(
            painter = painterResource(R.drawable.feather_left),
            contentDescription = null,
            modifier = Modifier.size(
                width = featherWidth,
                height = featherHeight
            ),
            contentScale = ContentScale.Fit
        )
        Column(
            modifier = Modifier
                .padding(horizontal = 8.dp, vertical = 4.dp)
                .height(featherHeight),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row() {
                val size = 16.dp
                Icon(
                    painter = painterResource(R.drawable.yandex_gpt_logo),
                    contentDescription = null,
                    modifier = Modifier
                        .size(size)
                        .align(Alignment.CenterVertically),
                    tint = Colors.iconTertiary
                )
                Text(
                    text = "YandexGPT",
                    style = Typography.bodyLarge,
                    color = Colors.textTertiary,
                    modifier = Modifier
                        .padding(start = 4.dp)
                )
            }
            Text(
                text = gptSummaryItem.text,
                style = Typography.bodyLarge,
                color = Colors.textPrimary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 4.dp)
            )
        }
        Image(
            painter = painterResource(R.drawable.feather_right),
            contentDescription = null,
            modifier = Modifier.size(
                width = featherWidth,
                height = featherHeight
            ),
            contentScale = ContentScale.Fit
        )
    }
}

@Preview
@Composable
private fun GptSummaryPreview() {
    CardDetailsTheme {
        GptSummary(
            gptSummaryItem = GptSummaryItem(
                text = "Some text"
            )
        )
    }
}