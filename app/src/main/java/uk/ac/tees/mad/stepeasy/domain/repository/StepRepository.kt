package uk.ac.tees.mad.stepeasy.domain.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity

interface StepRepository {
    suspend fun insertNewSteps(stepsEntity: StepsEntity)
    fun fetchStepList(): Flow<List<StepsEntity>>
    suspend fun deleteAllSteps()
}
