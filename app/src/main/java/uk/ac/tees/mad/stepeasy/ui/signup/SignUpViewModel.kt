package uk.ac.tees.mad.stepeasy.ui.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.mapAuthError

class SignUpViewModel(
    private val authRepository: AuthRepository,
    private val stepRepository: StepRepository
) : ViewModel() {

    private val _signUpUiState = MutableStateFlow(SignUpUiState())
    val signUpUiState = _signUpUiState.asStateFlow()

    fun onEmailChange(email: String) {
        _signUpUiState.value = _signUpUiState.value.copy(email = email)
    }

    fun onPasswordChange(password: String) {
        _signUpUiState.value = _signUpUiState.value.copy(password = password)
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _signUpUiState.value = _signUpUiState.value.copy(
            confirmPassword = confirmPassword
        )
    }

    fun onSubmit() {
        viewModelScope.launch {
            _signUpUiState.value = _signUpUiState.value.copy(
                isLoading = true
            )

            val result = authRepository.signUp(
                email = _signUpUiState.value.email,
                password = _signUpUiState.value.password
            )

            if (result.isSuccess) {
                stepRepository.loadOnLogin()

                _signUpUiState.value = _signUpUiState.value.copy(
                    isLoading = false,
                    error = null,
                    isSignUpSuccess = true
                )
            } else {
                val error = result.exceptionOrNull()

                _signUpUiState.value = _signUpUiState.value.copy(
                    isLoading = false,
                    isSignUpSuccess = false,
                    error = error?.let { mapAuthError(it) }
                )
            }
        }
    }
}
