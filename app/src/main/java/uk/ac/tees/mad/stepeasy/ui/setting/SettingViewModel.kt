package uk.ac.tees.mad.stepeasy.ui.setting

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.PreferenceManager

class SettingViewModel(
    private val preferenceManager: PreferenceManager,
    private val authRepository: AuthRepository,
    private val stepRepository: StepRepository
) : ViewModel() {

    private val _settingUiState = MutableStateFlow(SettingUiState())
    val settingUiState = _settingUiState.asStateFlow()

    init {
        loadSettings()
    }

    private fun loadSettings() {
        val email = preferenceManager.getUserEmail() ?: "abc@gmail.com"
        val loginDate = formatDate(preferenceManager.getLasLogin())

        _settingUiState.value = _settingUiState.value.copy(
            userEmail = email,
            lastLogin = loginDate
        )
    }

    private fun formatDate(timestamp: Long): String {
        val formatter = java.text.SimpleDateFormat(
            "d.M.yyyy",
            java.util.Locale.getDefault()
        )
        return formatter.format(java.util.Date(timestamp))
    }

    fun onResetClick() {
        viewModelScope.launch {
            _settingUiState.value = _settingUiState.value.copy(
                isResetting = true
            )

            stepRepository.deleteAllSteps()

            _settingUiState.value = _settingUiState.value.copy(
                isResetting = false
            )
        }
    }

    fun onLogoutClick() {
        viewModelScope.launch {
            _settingUiState.value = _settingUiState.value.copy(
                isLoading = true
            )

            val result = authRepository.signOut()

            if (result.isSuccess) {
                stepRepository.clearOnLogout()

                _settingUiState.value = _settingUiState.value.copy(
                    isLoading = false,
                    error = null,
                    isSignOutSuccess = true
                )
            } else {
                _settingUiState.value = _settingUiState.value.copy(
                    isLoading = false,
                    error = result.exceptionOrNull()?.message
                )
            }
        }
    }
}
