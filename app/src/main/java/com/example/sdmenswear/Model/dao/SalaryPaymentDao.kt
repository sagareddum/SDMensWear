package com.example.sdmenswear.Model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.sdmenswear.Model.entity.SalaryPayment
import kotlinx.coroutines.flow.Flow

@Dao
interface SalaryPaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(salary: SalaryPayment)

    @Query("SELECT * FROM salary_payments WHERE employee_id = :empId")
    fun getSalaryByEmployee(empId: Int): Flow<List<SalaryPayment>>

    @Query("UPDATE salary_payments SET paid = 1, payment_date = :date WHERE payment_id = :id")
    suspend fun markAsPaid(id: Int, date: String)
}
