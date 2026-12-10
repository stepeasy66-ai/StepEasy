package uk.ac.tees.mad.stepeasy.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import uk.ac.tees.mad.stepeasy.data.model.DailySteps

@Dao
interface StepsDao{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNewSteps(stepsEntity: StepsEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<StepsEntity>)

    @Query("DELETE FROM step_table")
    suspend fun deleteAllSteps()


    @Query("""
    SELECT SUM(numOfSteps) FROM step_table 
    WHERE date(timestamp / 1000, 'unixepoch', 'localtime') = date('now','localtime')
""")
    fun getTodaySteps(): Flow<Int?>

    @Query("""
    SELECT 
        date(timestamp / 1000, 'unixepoch', 'localtime') as day,
        SUM(numOfSteps) as totalSteps
    FROM step_table
    WHERE timestamp >= :startTime
    GROUP BY day
    ORDER BY day ASC
""")
    fun getWeeklySteps(startTime: Long): Flow<List<DailySteps>>
}