package uk.ac.tees.mad.stepeasy.ui.weekly_history

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import uk.ac.tees.mad.StepEasyApplication
import uk.ac.tees.mad.stepeasy.data.model.DailySteps
import uk.ac.tees.mad.stepeasy.di.viewModelFactory
import uk.ac.tees.mad.stepeasy.ui.theme.Dimens

@Composable
fun HistoryScreen(viewModel: HistoryViewModel = viewModel<HistoryViewModel>(
    factory = viewModelFactory {
        HistoryViewModel(
            stepRepository = StepEasyApplication.appModule.stepRepository
        )
    }
)){
    val uiState by viewModel.historyScreenUiState.collectAsStateWithLifecycle()
    HistoryScreenContent(uiState = uiState)
}

@Composable
fun HistoryScreenContent(uiState: HistoryScreenUiState) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = Dimens.paddingLarge,
                vertical = Dimens.paddingSmall),
        verticalArrangement = Arrangement.spacedBy(Dimens.spaceSmall)
    ) {
        items(uiState.weeklySteps) { steps ->
            StepCard(steps)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun HistoryScreenPreview() {
    HistoryScreenContent(uiState = HistoryScreenUiState())
}


@Composable
fun StepCard(step: DailySteps) {
    val progress = (step.totalSteps.toFloat() / 10000).coerceIn(0f, 1f)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        elevation = CardDefaults.cardElevation(
            defaultElevation = Dimens.elevationSmall
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Box(
                modifier = Modifier.size(110.dp),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    progress = progress,
                    strokeWidth = 10.dp,
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
                    modifier = Modifier.fillMaxSize()
                )

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${step.totalSteps}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "steps",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.size(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Default.DateRange,
                    contentDescription = "Date",
                    tint = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.size(6.dp))

                Text(
                    text = step.day,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}