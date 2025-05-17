package com.example.sdmenswear.Model.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import androidx.room.Upsert
import com.example.sdmenswear.Model.entity.BankAccount

@Dao
interface BankAccountDao {


    @Query("SELECT * FROM BankAccounts")
    fun getAllBankAccounts(): LiveData<List<BankAccount>>

    @Delete
    suspend fun deleteBankAccount(bankAccount: BankAccount)

    @Insert
    suspend fun insertBankAccount(bankAccount: BankAccount)

    @Update
    suspend fun updateBankAccount(bankAccount: BankAccount)




}