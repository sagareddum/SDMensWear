package com.example.sdmenswear.Model.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.sdmenswear.Model.entity.Supplier

@Dao
interface SupplierDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupplier(supplier: Supplier)

    @Query("SELECT * FROM Suppliers")
    fun getAllSuppliers(): LiveData<List<Supplier>>

    @Delete
    suspend fun deleteSupplier(supplier: Supplier)

    @Update
    suspend fun updateSupplier(supplier: Supplier)

    @Query("SELECT * FROM Suppliers WHERE SupplierID = :id")
    suspend fun getSupplierById(id: Int): Supplier?

    @Query("UPDATE Suppliers SET RemainingAmount = :remainingAmount WHERE SupplierID = :supplierId")
    suspend fun updateRemainingBalance(supplierId: Int, remainingAmount: Int)
}