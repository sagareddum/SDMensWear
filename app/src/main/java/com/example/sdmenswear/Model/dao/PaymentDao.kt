package com.example.sdmenswear.Model.dao


import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment


@Dao
interface PaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPayment(payment: Payment)

    @Query("SELECT * FROM Payments")
    fun getAllPayments(): LiveData<List<Payment>>

    @Delete
    suspend fun deletePayment(payment: Payment)

    @Update
    suspend fun updatePayment(payment: Payment)

    @Query("SELECT * FROM Payments WHERE SupplierId = :supplierId")
    suspend fun getPaymentsForSupplier(supplierId: Int): List<Payment>
}
