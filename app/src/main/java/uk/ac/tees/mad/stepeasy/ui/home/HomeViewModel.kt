package uk.ac.tees.mad.stepeasy.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.StepTrackingRepository

class HomeViewModel(private val stepTrackingRepository: StepTrackingRepository): ViewModel() {
    val steps = stepTrackingRepository.steps
    val isTracking = stepTrackingRepository.isTracking
    private val _homeUiState = MutableStateFlow(HomeUiState())
    val homeUiState = _homeUiState.asStateFlow()

    init {
        viewModelScope.launch {
       stepTrackingRepository.getTodaySteps().collect{
           _homeUiState.update {
               it.copy(
                   todaySteps = it.todaySteps
               )
           }
         }
        }
    }

    fun onButtonClick(){
        when{
            _homeUiState.value.isRunning -> stopAndSave()
            else -> startTracking()
        }
    }

    private fun startTracking() {
        if(_homeUiState.value.isRunning) return@startTracking
        _homeUiState.value = HomeUiState(isRunning = true)
        stepTrackingRepository.startTracking()
    }

   private fun stopAndSave() {
       stepTrackingRepository.saveSteps()
       _homeUiState.update {
           it.copy(
               isRunning = false
           )
       }
   }
}