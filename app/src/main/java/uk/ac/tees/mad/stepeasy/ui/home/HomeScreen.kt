package uk.ac.tees.mad.stepeasy.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import uk.ac.tees.mad.StepEasyApplication
import uk.ac.tees.mad.stepeasy.di.viewModelFactory
import uk.ac.tees.mad.stepeasy.ui.theme.Dimens
import uk.ac.tees.mad.stepeasy.ui.setting.SettingViewModel

@Composable
fun HomeScreen(
    onNavigateToLogin: () -> Unit,
    viewModel: HomeViewModel = viewModel<HomeViewModel>(
        factory = viewModelFactory {
            HomeViewModel(
                stepTrackingRepository = StepEasyApplication.appModule.stepTrackingRepository
            )
        }
    )
) {
    val settingViewModel: SettingViewModel = viewModel(
        factory = viewModelFactory {
            SettingViewModel(
                authRepository = StepEasyApplication.appModule.authRepository,
                preferenceManager = StepEasyApplication.appModule.preferenceManager,
                stepRepository = StepEasyApplication.appModule.stepRepository
            )
        }
    )
    val settingState by settingViewModel.settingUiState.collectAsStateWithLifecycle()
    val step by viewModel.steps.collectAsStateWithLifecycle()
    val isTracking by viewModel.isTracking.collectAsStateWithLifecycle()
    val uiState by viewModel.homeUiState.collectAsStateWithLifecycle()

    LaunchedEffect(settingState.isSignOutSuccess) {
        if (settingState.isSignOutSuccess) {
            onNavigateToLogin()
        }
    }

    HomeScreenContent(
        onStartClick = viewModel::onButtonClick,
        onResetClick = settingViewModel::onResetClick,
        onSignOutClick = settingViewModel::onLogoutClick,
        step = step,
        uiState = uiState,
        isTracking = isTracking
    )
}


@Composable
fun HomeScreenContent(
    onStartClick: () -> Unit,
    step: Int ,
    uiState: HomeUiState ,
    isTracking: Boolean,
    onResetClick: () -> Unit,
    onSignOutClick: () -> Unit
){
    Column (modifier = Modifier.fillMaxSize().padding(horizontal = Dimens.paddingLarge) ,
        horizontalAlignment = Alignment.CenterHorizontally){
        Spacer(Modifier.height(Dimens.paddingSmall))

        Row(modifier = Modifier.fillMaxWidth()) {
            if (isTracking) {
                Button({}) {
                    Text(
                        text = "Active"
                    )
                }
            }
        }
        Spacer(Modifier.height(Dimens.paddingSmall))
        StepCircularProgress(steps = uiState.todaySteps + step)
        Spacer(Modifier.height(Dimens.spaceMedium))
        Button(
            onClick = onStartClick,
            modifier = Modifier.fillMaxWidth(),
        ){
           when{
               isTracking -> Text(text = "Stop & Save")
               else -> Text(text = "Start Tracking")
           }
        }

        Spacer(Modifier.height(Dimens.spaceMedium))
        TextButton(onClick = onResetClick) {
            Text(text = "Reset History")
        }
        TextButton(onClick = onSignOutClick) {
            Text(text = "Sign Out")
        }
    }
}


@Composable
fun StepCircularProgress(
    steps: Int,
    goal: Int = 10000
) {

    val progress = (steps.toFloat() / goal).coerceIn(0f, 1f)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(220.dp)
    ) {

        CircularProgressIndicator(
            progress = progress,
            strokeWidth = 12.dp,
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            modifier = Modifier.fillMaxSize()
        )

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "$steps",
                style = MaterialTheme.typography.displayLarge
            )

            Text(
                text = "STEPS Today",
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Goal: $goal",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}


@Composable
@Preview(showBackground = true)
fun HomeScreenPreview(){
    HomeScreenContent(
        onStartClick = {} ,
        step = 0 ,
        uiState = HomeUiState() ,
        isTracking = true,
        onResetClick = {},
        onSignOutClick = {}
    )
}