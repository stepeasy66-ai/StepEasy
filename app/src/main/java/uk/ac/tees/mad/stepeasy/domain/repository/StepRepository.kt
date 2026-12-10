package uk.ac.tees.mad.stepeasy.domain.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity
import uk.ac.tees.mad.stepeasy.data.model.DailySteps

interface StepRepository {
    suspend fun insertNewSteps(stepsEntity: StepsEntity)
    suspend fun deleteAllSteps()

    fun getTodayStep():Flow<Int?>

    fun getWeeklySteps(): Flow<List<DailySteps>>

    suspend fun loadOnLogin()
    suspend fun clearOnLogout()
}
