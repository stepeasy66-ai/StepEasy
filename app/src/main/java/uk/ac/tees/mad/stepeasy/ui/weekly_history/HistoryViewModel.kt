package uk.ac.tees.mad.stepeasy.ui.weekly_history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository

class HistoryViewModel(private val stepRepository: StepRepository)
    : ViewModel(){
        private val _historyUiState = MutableStateFlow(HistoryScreenUiState())
    val historyScreenUiState = _historyUiState.asStateFlow()

    init {
       viewModelScope.launch {
           _historyUiState.update {
               it.copy(
                   isLoading = true
               )
           }

           stepRepository.getWeeklySteps().collect { list->
               _historyUiState.update {
                   it.copy(
                       weeklySteps = list ,
                       isLoading = false ,
                   )
               }
           }
       }
    }
}