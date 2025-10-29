package com.example.sdmenswear.Model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.sdmenswear.Model.entity.Employee

import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(employee: Employee)

    @Update
    suspend fun update(employee: Employee)

    @Query("SELECT * FROM employees WHERE shop_id = :shopId")
    fun getEmployeesByShop(shopId: Int): Flow<List<Employee>>

    @Query("UPDATE employees SET is_active = 0 WHERE employee_id = :id")
    suspend fun deactivateEmployee(id: Int)
}
