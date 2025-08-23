package com.example.sdmenswear.Model.dao


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.sdmenswear.Model.entity.Payment


@Dao
interface PaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayment(payment: Payment)

    @Query("SELECT * FROM Payments")
    suspend fun getAllPayments(): List<Payment>

    @Delete
    suspend fun deletePayment(payment: Payment)

    @Update
    suspend fun updatePayment(payment: Payment)

    @Query("SELECT * FROM Payments WHERE SupplierId = :supplierId")
    suspend fun getPaymentsForSupplier(supplierId: Int): List<Payment>



}
