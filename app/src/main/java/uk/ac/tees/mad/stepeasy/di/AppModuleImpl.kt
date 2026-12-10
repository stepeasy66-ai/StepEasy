package uk.ac.tees.mad.stepeasy.di

import android.content.Context
import androidx.room.Room
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import uk.ac.tees.mad.stepeasy.data.local.StepDatabase
import uk.ac.tees.mad.stepeasy.data.local.StepsDao
import uk.ac.tees.mad.stepeasy.data.remote.FirebaseDataSource
import uk.ac.tees.mad.stepeasy.data.repository.AuthRepositoryImpl
import uk.ac.tees.mad.stepeasy.data.repository.StepRepositoryImpl
import uk.ac.tees.mad.stepeasy.data.repository.StepServiceController
import uk.ac.tees.mad.stepeasy.data.repository.StepTrackingRepositoryImpl
import uk.ac.tees.mad.stepeasy.domain.repository.AuthRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepRepository
import uk.ac.tees.mad.stepeasy.domain.repository.StepTrackingRepository
import uk.ac.tees.mad.stepeasy.utils.PreferenceManager

class AppModuleImpl(private val context : Context) : AppModule {
    override val firebaseAuth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }
    override val firebaseFirestore: FirebaseFirestore by lazy {
        FirebaseFirestore.getInstance()
    }
    override val authRepository: AuthRepository by lazy {
        AuthRepositoryImpl(
            firebaseAuth = firebaseAuth ,
            firebaseFirestore = firebaseFirestore ,
            preferenceManager = preferenceManager
        )
    }
    override val preferenceManager: PreferenceManager by lazy {
        PreferenceManager(context)
    }

    override val db by lazy {
        Room.databaseBuilder(
            context ,
            StepDatabase::class.java ,
            "step_database"
        ).build()
    }

    override val stepsDao: StepsDao by lazy {
        db.getStepDao()
    }

    override val firebaseDataSource: FirebaseDataSource by lazy {
        FirebaseDataSource(
            firebaseAuth = firebaseAuth ,
            firebaseFirestore = firebaseFirestore
        )
    }

    override val stepRepository: StepRepository by lazy {
        StepRepositoryImpl(
            stepsDao = stepsDao,
            firebaseDataSource = firebaseDataSource,
        )
    }

    override val controller: StepServiceController by lazy {
        StepServiceController(
            context = context
        )
    }

    override val stepTrackingRepository: StepTrackingRepository by lazy {
        StepTrackingRepositoryImpl(
            controller = controller ,
            stepRepository = stepRepository
        )
    }
}