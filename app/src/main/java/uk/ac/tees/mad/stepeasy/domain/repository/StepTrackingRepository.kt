package uk.ac.tees.mad.stepeasy.domain.repository

import kotlinx.coroutines.flow.StateFlow

interface StepTrackingRepository {
    val steps: StateFlow<Int>
    val isTracking: StateFlow<Boolean>
    fun startTracking()
    fun stopTracking()
    fun saveSteps()
}