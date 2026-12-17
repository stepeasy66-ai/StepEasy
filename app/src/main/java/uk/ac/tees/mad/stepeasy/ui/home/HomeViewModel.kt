package uk.ac.tees.mad.stepeasy.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.StepTrackingRepository

class HomeViewModel(
    private val stepTrackingRepository: StepTrackingRepository
) : ViewModel() {

    val steps = stepTrackingRepository.steps
    val isTracking = stepTrackingRepository.isTracking

    private val _homeUiState = MutableStateFlow(HomeUiState())
    val homeUiState = _homeUiState.asStateFlow()

    init {
        viewModelScope.launch {
            stepTrackingRepository.getTodaySteps().collect { savedSteps ->
                // Show the steps already saved for today.
                _homeUiState.value = _homeUiState.value.copy(
                    todaySteps = savedSteps ?: 0
                )
            }
        }
    }

    fun onButtonClick() {
        if (_homeUiState.value.isRunning) {
            stopAndSave()
        } else {
            startTracking()
        }
    }

    private fun startTracking() {
        if (_homeUiState.value.isRunning) {
            return
        }

        _homeUiState.value = _homeUiState.value.copy(
            isRunning = true
        )
        stepTrackingRepository.startTracking()
    }

    private fun stopAndSave() {
        stepTrackingRepository.saveSteps()

        _homeUiState.value = _homeUiState.value.copy(
            isRunning = false
        )
    }
}
