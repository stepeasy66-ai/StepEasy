package uk.ac.tees.mad.stepeasy.ui.setting

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import uk.ac.tees.mad.StepEasyApplication
import uk.ac.tees.mad.stepeasy.di.viewModelFactory
import uk.ac.tees.mad.stepeasy.ui.theme.Dimens

@Composable
fun SettingScreen(
    viewModel: SettingViewModel = viewModel<SettingViewModel>(
        factory = viewModelFactory {
            SettingViewModel(
                authRepository = StepEasyApplication.appModule.authRepository ,
                preferenceManager = StepEasyApplication.appModule.preferenceManager  ,
                stepRepository = StepEasyApplication.appModule.stepRepository
            )
        }
    ) ,
    onNavigateToLogin:()-> Unit
){
    val uiState by viewModel.settingUiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isSignOutSuccess) {
        if (uiState.isSignOutSuccess) {
            onNavigateToLogin()
        }
    }


    SettingScreenContent(
        uiState = uiState ,
        onSignOutCLick = viewModel ::onLogoutClick ,
        onResetCLick = viewModel ::onResetClick
    )
}

@Composable
fun SettingScreenContent(
    uiState : SettingUiState ,
    onSignOutCLick :()-> Unit ,
    onResetCLick :()-> Unit ,
){
    Column (
        modifier = Modifier.fillMaxSize().padding(top = Dimens.paddingSmall) ,
        verticalArrangement = Arrangement.spacedBy(Dimens.paddingSmall)
    ){
        ProfileCard(
            userEmail = uiState.userEmail ,
            lastLogin = uiState.lastLogin ,
        )
        ResetCard(onResetCLick = onResetCLick ,
            isResetting = uiState.isResetting)
        Spacer(modifier = Modifier.weight(1f))
        OutlinedButton(onClick = onSignOutCLick ,
            modifier = Modifier.fillMaxWidth().padding(horizontal = Dimens.paddingLarge)) {

            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                else -> {
                    Text(
                        text = "SignOut" ,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

@Composable
fun ResetCard(modifier: Modifier = Modifier ,
              onResetCLick: () -> Unit ,
              isResetting : Boolean){

    val infiniteTransition = rememberInfiniteTransition(label = "")
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = if (isResetting) 360f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1000,
                easing = LinearEasing
            )
        ),
        label = ""
    )

    Card (modifier = modifier.fillMaxWidth().padding(horizontal = Dimens.paddingLarge) ,
        elevation = CardDefaults.cardElevation(
            defaultElevation = Dimens.elevationSmall
        ) ,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ) ,
        shape = MaterialTheme.shapes.medium){
        Row(modifier = Modifier.fillMaxWidth().padding(Dimens.paddingSmall) ,
            verticalAlignment = Alignment.CenterVertically){
            Box(modifier = Modifier.size(48.dp)){
                Icon(
                    imageVector = Icons.Default.Restore ,
                    contentDescription = "reset" ,
                    modifier = Modifier.fillMaxSize().rotate(rotation).clickable{
                        onResetCLick()
                    }
                )
            }
            Spacer(modifier = Modifier.width(Dimens.paddingSmall))
            Text(
                text = "Reset History" ,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ProfileCard(modifier: Modifier = Modifier ,
                userEmail : String ,
                lastLogin : String){
    Card(modifier = modifier.fillMaxWidth().padding(horizontal = Dimens.paddingLarge) ,
        elevation = CardDefaults.cardElevation(
            defaultElevation = Dimens.elevationSmall
        ) ,
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )) {
        Row (modifier = Modifier.fillMaxWidth().padding(Dimens.paddingSmall) ,
            verticalAlignment = Alignment.CenterVertically){
            Box(modifier = Modifier.size(48.dp) ,
                contentAlignment = Alignment.Center){
                Icon(
                    imageVector = Icons.Default.VerifiedUser ,
                    contentDescription = "user" ,
                    modifier = Modifier.fillMaxSize()
                 )
            }
            Spacer(modifier = Modifier.width(Dimens.paddingSmall))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = userEmail
                )
                Text(
                    text = "last login at : $lastLogin"
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun SettingScreenPreview(){
    SettingScreenContent(
        uiState = SettingUiState() ,
        onSignOutCLick = {} ,
        onResetCLick = {}
    )
}