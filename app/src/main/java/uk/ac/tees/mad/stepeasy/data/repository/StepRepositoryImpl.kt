package uk.ac.tees.mad.stepeasy.data.repository

import android.util.Log
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import uk.ac.tees.mad.stepeasy.data.local.StepsDao
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity
import uk.ac.tees.mad.stepeasy.data.model.DailySteps
import uk.ac.tees.mad.stepeasy.data.remote.FirebaseDataSource
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.utils.getStartOfLast7Days

class StepRepositoryImpl (private val stepsDao: StepsDao ,
    private val firebaseDataSource: FirebaseDataSource) : StepRepository {
    override suspend fun insertNewSteps(stepsEntity: StepsEntity) {
            firebaseDataSource
                .postStep(stepsEntity)
                .onSuccess {
                    stepsDao.insertNewSteps(stepsEntity)
                }.onFailure {error->
                    Log.d("Repo" , "error : ${error.message}")
                }
    }

    override suspend fun deleteAllSteps() {
        stepsDao.deleteAllSteps()
        firebaseDataSource.resetHistory()
    }

    override fun getTodayStep(): Flow<Int?> {
        return stepsDao.getTodaySteps()
    }

    override fun getWeeklySteps(): Flow<List<DailySteps>> {
        return stepsDao.getWeeklySteps(getStartOfLast7Days())
    }

    override suspend fun loadOnLogin(){
           firebaseDataSource
                .loadOnLogin()
               .onSuccess { list->
                   stepsDao.insertAll(list)
               }
               .onFailure {}
    }

    override suspend fun clearOnLogout() {
        stepsDao.deleteAllSteps()
    }
}