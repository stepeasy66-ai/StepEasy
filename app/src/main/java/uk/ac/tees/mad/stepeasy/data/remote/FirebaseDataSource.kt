package uk.ac.tees.mad.stepeasy.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import uk.ac.tees.mad.stepeasy.data.local.StepsEntity

class FirebaseDataSource(private val firebaseAuth: FirebaseAuth ,
    private val firebaseFirestore: FirebaseFirestore){

    suspend fun loadOnLogin(): Result<List<StepsEntity>> {
        return try {
            val uid = firebaseAuth.currentUser?.uid
                ?: return Result.failure(Exception("User not logged in"))

            val snapshot = firebaseFirestore
                .collection("users")
                .document(uid)
                .collection("history")
                .get()
                .await()

            val stepsList = snapshot.documents.mapNotNull { doc ->
                doc.toObject(StepsEntity::class.java)
            }
            Result.success(stepsList)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun postStep(stepsEntity: StepsEntity): Result<Unit> {
        return try {
            val uid = firebaseAuth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))

            firebaseFirestore
                .collection("users")
                .document(uid)
                .collection("history")
                .add(stepsEntity)
                .await()

            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }


    suspend fun resetHistory(): Result<Unit> {
        return try {
            val uid = firebaseAuth.currentUser?.uid
                ?: return Result.failure(Exception("User not logged in"))

            val collectionRef = firebaseFirestore
                .collection("users")
                .document(uid)
                .collection("history")

            val snapshot = collectionRef.get().await()

            val batch = firebaseFirestore.batch()

            snapshot.documents.forEach { document ->
                batch.delete(document.reference)
            }
            batch.commit().await()

            Result.success(Unit)

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}