package uk.ac.tees.mad.stepeasy.ui.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.mapAuthError

class SignInViewModel(
    private val authRepository: AuthRepository,
    private val stepRepository: StepRepository
) : ViewModel() {

    private val _signInUiState = MutableStateFlow(SignInUiState())
    val signInUiState = _signInUiState.asStateFlow()

    fun onEmailChange(email: String) {
        _signInUiState.value = _signInUiState.value.copy(email = email)
    }

    fun onPasswordChange(password: String) {
        _signInUiState.value = _signInUiState.value.copy(password = password)
    }

    fun onSubmit() {
        viewModelScope.launch {
            _signInUiState.value = _signInUiState.value.copy(
                isLoading = true
            )

            val result = authRepository.signIn(
                email = _signInUiState.value.email,
                password = _signInUiState.value.password
            )

            if (result.isSuccess) {
                stepRepository.loadOnLogin()

                _signInUiState.value = _signInUiState.value.copy(
                    isLoading = false,
                    isLoginSuccess = true,
                    error = null
                )
            } else {
                val error = result.exceptionOrNull()

                _signInUiState.value = _signInUiState.value.copy(
                    isLoading = false,
                    isLoginSuccess = false,
                    error = error?.let { mapAuthError(it) }
                )
            }
        }
    }
}
