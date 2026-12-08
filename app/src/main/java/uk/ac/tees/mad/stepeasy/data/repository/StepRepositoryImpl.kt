package uk.ac.tees.mad.stepeasy.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import uk.ac.tees.mad.stepeasy.data.local.StepsDao
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository

class StepRepositoryImpl (private val stepsDao: StepsDao) : StepRepository {
    override suspend fun insertNewSteps(stepsEntity: StepsEntity) {
        stepsDao.insertNewSteps(stepsEntity)
    }

    override fun fetchStepList(): Flow<List<StepsEntity>> {
        TODO("Not yet implemented")
    }

    override suspend fun deleteAllSteps() {
        stepsDao.deleteAllSteps()
    }

}