package uk.ac.tees.mad.stepeasy.data.repository

import android.os.Build
import android.util.Log
import androidx.annotation.RequiresApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepTrackingRepository

class StepTrackingRepositoryImpl(
    private val controller: StepServiceController,
    private val stepRepository: StepRepository
) : StepTrackingRepository {
    init {
        observeSaveTrigger()
    }

    private fun observeSaveTrigger(){
        CoroutineScope(Dispatchers.IO).launch {
            StepRepositoryInternal.saveTrigger.collect { shouldSave ->
                if (shouldSave) {
                    val steps = StepRepositoryInternal.getCurrentSteps()
                    Log.d("StepTrackingRepositoryImpl", "Saving steps: $steps")
                    stepRepository.insertNewSteps(createEntity(steps))
                    StepRepositoryInternal.resetSaveTrigger()
                }
            }
        }
    }


    override val steps: StateFlow<Int> =
        StepRepositoryInternal.steps
    override val isTracking: StateFlow<Boolean> =
        StepRepositoryInternal.isTracking

    @RequiresApi(Build.VERSION_CODES.O)
    override fun startTracking() {
        controller.start()
    }

    override fun stopTracking() {
        controller.stop()
    }
    override fun saveSteps() {
        controller.save()
    }

    override fun getTodaySteps(): Flow<Int?> {
        return stepRepository.getTodayStep()
    }


}

fun createEntity(step :Int): StepsEntity =
    StepsEntity(
    numOfSteps = step  ,
        timestamp = System.currentTimeMillis()
    )