package uk.ac.tees.mad.stepeasy.ui.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.utils.PreferenceManager

class SplashViewModel(private val preferenceManager: PreferenceManager)
    : ViewModel() {
    private val _splashUiState = MutableStateFlow<SplashUiState>(SplashUiState.Loading)
    val splashUiState: StateFlow<SplashUiState> = _splashUiState

    init {
        resolveSplash()
    }

    private fun resolveSplash() {
        viewModelScope.launch {
            val isLoggedIn = preferenceManager.isUserLoggedIn()

            delay(2000)

            when {
                isLoggedIn -> {
                    _splashUiState.value = SplashUiState.NavigateToHome
                }
                else -> {
                    _splashUiState.value = SplashUiState.NavigateToLogin
                }
            }
        }
    }
}