package ru.kram.sandbox.features.tvcompose.details.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import org.koin.core.KoinApplication
import ru.kram.sandbox.features.tvcompose.details.di.CardDetailsScope
import ru.kram.sandbox.features.tvcompose.details.di.cardDetailsModule
import ru.kram.sandbox.features.tvcompose.details.presentation.composable.GptSummary
import ru.kram.sandbox.features.tvcompose.details.presentation.composable.Parameters
import ru.kram.sandbox.features.tvcompose.details.presentation.composable.ShortDescription
import ru.kram.sandbox.features.tvcompose.details.presentation.composable.Title
import ru.kram.sandbox.features.tvcompose.details.presentation.composable.TrailerPlayer
import ru.kram.sandbox.features.tvcompose.details.presentation.model.CardDetailsState
import ru.kram.sandbox.features.tvcompose.details.presentation.model.TitleItem
import ru.kram.sandbox.features.tvcompose.details.presentation.theme.CardDetailsTheme
import ru.kram.sandbox.features.tvcompose.utils.rememberScope
import timber.log.Timber

@Composable
fun CardDetailsScreen(
    contentId: String,
    modifier: Modifier = Modifier
) {
    val scope = rememberScope<CardDetailsScope>()

    val viewModel: CardDetailsViewModel = koinViewModel(
        scope = scope
    )

    LaunchedEffect(Unit) {
        initDI()
        viewModel.loadCardDetails(contentId)
    }

    val state by viewModel.state.collectAsStateWithLifecycle()
    val stateRef = state

    if (stateRef != null) {
        CardDetailsTheme {
            Box(modifier = modifier.fillMaxSize()) {
                TrailerPlayer(
                    videoItem = stateRef.trailer,
                )
                if (stateRef.state != CardDetailsState.Trailer) {
                    Paranja()
                }
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .fillMaxWidth(0.75f)
                        .padding(
                            horizontal = 60.dp
                        )
                        .padding(
                            top = 40.dp,
                        ),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Title(
                        titleItem = stateRef.titleItem,
                        modifier = Modifier,
                    )
                    Parameters(
                        parametersItem = stateRef.parametersItem,
                        modifier = Modifier,
                    )
                    ShortDescription(
                        text = stateRef.shortDescription,
                        modifier = Modifier,
                    )
                    GptSummary(
                        gptSummaryItem = stateRef.gptSummaryItem,
                        modifier = Modifier,
                    )
                }
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            Timber.d("CardDetailsScreen disposed")
            scope.close()
        }
    }
}

@Composable
private fun Paranja() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.75f))
    )
}

private fun initDI(): KoinApplication {
    return KoinApplication
        .init()
        .modules(cardDetailsModule)
}