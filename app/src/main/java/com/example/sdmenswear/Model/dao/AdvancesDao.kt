package com.example.sdmenswear.Model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.sdmenswear.Model.entity.Advance
import kotlinx.coroutines.flow.Flow

@Dao
interface AdvanceDao {
    @Insert
    suspend fun insert(advance: Advance)

    @Query("SELECT * FROM advances WHERE employee_id = :empId")
    fun getAdvancesByEmployee(empId: Int): Flow<List<Advance>>
}
