package com.example.sdmenswear.Model.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
//import com.example.sdmenswear.Model.entity.EmptyCheck

//@Dao
//interface EmptyCheckDao {
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertEmptyCheck(emptyCheck: EmptyCheck)
//
//    @Query("SELECT * FROM EmptyChecks")
//    fun getAllEmptyChecks(): LiveData<List<EmptyCheck>>
//
//    @Delete
//    suspend fun deleteEmptyCheck(emptyCheck: EmptyCheck)
//
//    @Update
//    suspend fun updateEmptyCheck(emptyCheck: EmptyCheck)
//}
