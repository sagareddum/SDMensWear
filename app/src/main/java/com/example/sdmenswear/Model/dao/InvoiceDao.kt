package com.example.sdmenswear.Model.dao


import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.sdmenswear.Model.entity.Invoice

@Dao
interface InvoiceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoice(invoice: Invoice)

    @Query("SELECT * FROM Invoices")
    fun getAllInvoices(): LiveData<List<Invoice>>

    @Delete
    suspend fun deleteInvoice(invoice: Invoice)

    @Update
    suspend fun updateInvoice(invoice: Invoice)

    @Query("SELECT * FROM Invoices WHERE SupplierId = :supplierId")
    suspend fun getInvoicesForSupplier(supplierId: Int): List<Invoice>


}