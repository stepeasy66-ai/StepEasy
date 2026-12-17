package uk.ac.tees.mad.stepeasy.ui.signup

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import uk.ac.tees.mad.StepEasyApplication
import uk.ac.tees.mad.stepeasy.di.viewModelFactory
import uk.ac.tees.mad.stepeasy.ui.signin.component.CustomTextField
import uk.ac.tees.mad.stepeasy.ui.theme.Dimens

@Composable
fun SignUpScreen(
    viewModel: SignUpViewModel = viewModel<SignUpViewModel>(
        factory = viewModelFactory {
            SignUpViewModel(
                authRepository = StepEasyApplication.appModule.authRepository ,
                stepRepository = StepEasyApplication.appModule.stepRepository
            )
        }
    ) ,
    navigateToHome :()-> Unit ,
    navigateToSignIn:()-> Unit
){
    val uiState by viewModel.signUpUiState.collectAsStateWithLifecycle()
    LaunchedEffect(uiState.isSignUpSuccess) {
        if (uiState.isSignUpSuccess){
            navigateToHome()
        }
    }
    SignUpScreenContent(
        uiState = uiState,
        onSignInClick = navigateToSignIn,
        onSubmitClick = viewModel ::onSubmit,
        onEmailChange = viewModel :: onEmailChange,
        onPasswordChange = viewModel :: onPasswordChange,
        onConfirmPasswordChange = viewModel::onConfirmPasswordChange
    )

}

@Composable
fun SignUpScreenContent(
    uiState : SignUpUiState,
    onSignInClick:()-> Unit,
    onSubmitClick :()-> Unit,
    onEmailChange :(String)->Unit,
    onPasswordChange:(String)-> Unit ,
    onConfirmPasswordChange:(String)->Unit){
    Box(modifier = Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.background) ,
        contentAlignment = Alignment.Center){
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Dimens.paddingLarge)
                .imePadding(),
            elevation = CardDefaults.cardElevation(
                defaultElevation = Dimens.elevationSmall
            ),
            shape = MaterialTheme.shapes.medium,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.paddingLarge, vertical = Dimens.paddingLarge),
                verticalArrangement = Arrangement.spacedBy(Dimens.spaceSmall)
            ) {

                Text(
                    text = "Welcome to StepEasy",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )

                CustomTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = uiState.email,
                    onValueChange = onEmailChange,
                    label = "email",
                    placeholder = "abc@gmail.com",
                    icon = Icons.Default.Email
                )

                CustomTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = uiState.password,
                    onValueChange = onPasswordChange,
                    label = "password",
                    placeholder = "11111111",
                    icon = Icons.Default.Lock
                )

                CustomTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = uiState.confirmPassword,
                    onValueChange = onConfirmPasswordChange,
                    label = "confirm password",
                    placeholder = "11111111",
                    icon = Icons.Default.Lock
                )

                Button(
                    enabled = uiState.canSubmit,
                    onClick = onSubmitClick,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    when{
                        uiState.isLoading->{
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp) ,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        else->{
                            Text(
                                text = "Sign Up",
                            )
                        }
                    }
                }

                Text(
                    text = "Already have an account? Sign in",
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onSignInClick()
                        },
                    textAlign = TextAlign.Center
                )

                uiState.error?.let {
                    Text(
                        text = it,
                        modifier = Modifier.fillMaxWidth().padding(top = Dimens.paddingSmall),
                        textAlign = TextAlign.Center ,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SignUpScreenPreview(){
    SignUpScreenContent(
        uiState = SignUpUiState() ,
        {},
        {},
        {},
        {},
        {}
    )
}