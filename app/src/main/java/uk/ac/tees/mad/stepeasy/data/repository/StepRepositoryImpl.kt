package uk.ac.tees.mad.stepeasy.data.repository

import kotlinx.coroutines.flow.Flow
import uk.ac.tees.mad.stepeasy.data.local.StepsDao
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository

class StepRepositoryImpl(private val stepsDao: StepsDao) : StepRepository {
    override suspend fun insertNewSteps(stepsEntity: StepsEntity) {
        stepsDao.insertNewSteps(stepsEntity)
    }

    override fun fetchStepList(): Flow<List<StepsEntity>> {
        return stepsDao.fetchStepList()
    }

    override suspend fun deleteAllSteps() {
        stepsDao.deleteAllSteps()
    }
}