package uk.ac.tees.mad.stepeasy.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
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
}

fun createEntity(step :Int): StepsEntity =
    StepsEntity(
    numOfSteps = step ,
    date = "23.2.2026"
    )