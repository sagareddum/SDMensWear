package com.example.sdmenswear.Model.dao


import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice

@Dao
interface InvoiceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoice(invoice: Invoice)

    @Query("SELECT * FROM Invoices")
    suspend fun getAllInvoices(): List<Invoice>

    @Delete
    suspend fun deleteInvoice(invoice: Invoice)

    @Update
    suspend fun updateInvoice(invoice: Invoice)

    @Query("SELECT * FROM Invoices WHERE SupplierID = :supplierId ORDER BY InvoiceDate ASC, InvoiceID ASC")
    suspend fun getInvoicesForSupplier(supplierId: Int): List<Invoice>

    @Query("SELECT * FROM DebitNotes  WHERE InvoiceID = :invoiceId")
    suspend fun getReturnsById(invoiceId: Int): List<DebitNote>

    @Update
    suspend fun updateInvoices(invoices: List<Invoice>)



}