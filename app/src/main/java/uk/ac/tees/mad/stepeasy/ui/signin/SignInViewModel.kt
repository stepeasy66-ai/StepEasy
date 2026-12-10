package uk.ac.tees.mad.stepeasy.ui.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.mapAuthError

class SignInViewModel(private val authRepository: AuthRepository ,
    private val stepRepository: StepRepository
) : ViewModel() {

    private val _signInUiState = MutableStateFlow(SignInUiState())
    val signInUiState = _signInUiState.asStateFlow()

    fun onEmailChange(email: String) {
        _signInUiState.update {
            it.copy(
                email = email
            )
        }
    }

    fun onPasswordChange(password: String) {
        _signInUiState.update {
            it.copy(
                password = password
            )
        }
    }

    fun onSubmit() {
        viewModelScope.launch {
            _signInUiState.update {
                it.copy(
                    isLoading = true
                )
            }

            authRepository
                .signIn(
                    email = _signInUiState.value.email,
                    password = _signInUiState.value.password
                )
                .onFailure { error ->
                    _signInUiState.update {
                        it.copy(
                            isLoading = false,
                            isLoginSuccess = false,
                            error = mapAuthError(error)
                        )
                    }
                }
                .onSuccess {
                    stepRepository.loadOnLogin()
                    _signInUiState.update {
                        it.copy(
                            isLoading = false,
                            isLoginSuccess = true,
                            error = null
                        )
                    }
                }
        }
    }
}