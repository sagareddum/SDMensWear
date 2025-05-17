package com.example.sdmenswear.Model.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.sdmenswear.Model.entity.DebitNote


@Dao
interface DebitNoteDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDebitNote(debitNote: DebitNote)

    @Query("SELECT * FROM DebitNotes")
    fun getAllDebitNotes(): LiveData<List<DebitNote>>

    @Delete
    suspend fun deleteDebitNote(debitNote: DebitNote)

    @Update
    suspend fun updateDebitNote(debitNote: DebitNote)

    @Query("""
    SELECT DebitNotes.* 
    FROM DebitNotes 
    INNER JOIN Invoices ON DebitNotes.InvoiceID = Invoices.InvoiceID 
    WHERE Invoices.SupplierID = :supplierId
""")
    suspend fun getReturnsForSupplier(supplierId: Int): List<DebitNote>


}