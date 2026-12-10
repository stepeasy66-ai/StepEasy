package uk.ac.tees.mad.stepeasy.ui.setting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.PreferenceManager

class SettingViewModel(private val preferenceManager: PreferenceManager ,
    private val authRepository: AuthRepository ,
    private val stepRepository: StepRepository) : ViewModel() {
    private val _settingUiState = MutableStateFlow(SettingUiState())
    val settingUiState = _settingUiState.asStateFlow()

    init {
        resolveSetting()
    }

    private fun resolveSetting(){
        _settingUiState.update {
            it.copy(
                userEmail = preferenceManager.getUserEmail() ?:"abc@gmail.com" ,
                lastLogin = formatDate(
                    timestamp = preferenceManager.getLasLogin()
                )
            )
        }
    }

    private  fun formatDate(timestamp: Long): String {
        val formatter = java.text.SimpleDateFormat("d.M.yyyy", java.util.Locale.getDefault())
        return formatter.format(java.util.Date(timestamp))
    }

    fun onResetClick() {
        viewModelScope.launch {
            _settingUiState.update {
                it.copy(
                    isResetting = true
                )
            }
            stepRepository.deleteAllSteps()
            _settingUiState.update {
                it.copy(
                    isResetting = false
                )
            }
        }
    }


    fun onLogoutClick(){
        viewModelScope.launch {
            _settingUiState.update {
                it.copy(isLoading = true)
            }
            authRepository
                .signOut()
                .onFailure {error->
                    _settingUiState.update {
                        it.copy(
                            isLoading = false ,
                            error = error.message
                        )
                    }
                }
                .onSuccess {
                    stepRepository.clearOnLogout()
                    _settingUiState.update {
                        it.copy(
                            isLoading = false ,
                            error = null ,
                            isSignOutSuccess = true
                        )
                    }
                }
        }
    }
}
