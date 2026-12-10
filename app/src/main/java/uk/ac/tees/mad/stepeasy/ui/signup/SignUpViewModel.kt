package uk.ac.tees.mad.stepeasy.ui.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.mapAuthError

class SignUpViewModel(private val authRepository: AuthRepository ,
    private val stepRepository: StepRepository) : ViewModel() {
    private val _signUpUiState = MutableStateFlow(SignUpUiState())
    val signUpUiState = _signUpUiState.asStateFlow()


    fun onEmailChange(email : String){
        _signUpUiState.update {
            it.copy(
                email = email
            )
        }
    }

    fun onPasswordChange(password : String){
        _signUpUiState.update {
            it.copy(
                password = password
            )
        }
    }

    fun onConfirmPasswordChange(confirmPassword : String){
        _signUpUiState.update {
            it.copy(
                confirmPassword = confirmPassword
            )
        }
    }

    fun onSubmit(){
        viewModelScope.launch {
            _signUpUiState.update {
                it.copy(
                    isLoading =  true
                )
            }

            authRepository
                .signUp(email = _signUpUiState.value.email , password = _signUpUiState.value.password)
                .onSuccess {
                    stepRepository.loadOnLogin()
                    _signUpUiState.update {
                        it.copy(
                            isLoading = false ,
                            error = null ,
                            isSignUpSuccess = true
                        )
                    }
                }
                .onFailure {error->
                    _signUpUiState.update {
                        it.copy(
                            isLoading = false ,
                            isSignUpSuccess = false,
                            error = mapAuthError(error)
                        )
                    }
                }
        }
    }
}