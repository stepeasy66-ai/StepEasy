package uk.ac.tees.mad.stepeasy.ui.weekly_history

import uk.ac.tees.mad.stepeasy.data.model.DailySteps

data class HistoryScreenUiState(
    val isLoading : Boolean = false ,
    val weeklySteps : List<DailySteps> = emptyList() ,
    val error : String? = null
)