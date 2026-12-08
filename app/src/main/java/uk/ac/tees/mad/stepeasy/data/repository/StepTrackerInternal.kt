package uk.ac.tees.mad.stepeasy.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object StepRepositoryInternal {

    private val _steps = MutableStateFlow(0)
    val steps: StateFlow<Int> = _steps

    private val _saveTrigger = MutableStateFlow(false)
    val saveTrigger: StateFlow<Boolean> = _saveTrigger

    private val _isTracking = MutableStateFlow(false)
    val isTracking: StateFlow<Boolean> = _isTracking

    fun setTrackingState(value: Boolean) {
        _isTracking.value = value
    }

    fun updateSteps(value: Int) {
        _steps.value = value
    }

    fun getCurrentSteps(): Int = _steps.value

    fun triggerSave() {
        _saveTrigger.value = true
    }

    fun resetSaveTrigger() {
        _saveTrigger.value = false
    }
}