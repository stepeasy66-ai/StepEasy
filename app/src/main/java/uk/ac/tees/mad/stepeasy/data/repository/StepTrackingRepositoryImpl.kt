package uk.ac.tees.mad.stepeasy.data.repository

import kotlinx.coroutines.flow.StateFlow
import uk.ac.tees.mad.stepeasy.domain.repository.StepTrackingRepository
import uk.ac.tees.mad.stepeasy.foreground_service.StepTrackerService

class StepTrackingRepositoryImpl(
    private val stepServiceController: StepServiceController
) : StepTrackingRepository {

    override val steps: StateFlow<Int> = StepTrackerService.steps
    override val isTracking: StateFlow<Boolean> = StepTrackerService.isTracking

    override fun startTracking() {
        stepServiceController.start()
    }

    override fun saveSteps() {
        stepServiceController.save()
    }

    override fun stopTracking() {
        stepServiceController.stop()
    }
}
