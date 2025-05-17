package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey



@Entity(tableName = "BankAccounts")
data class BankAccount(
    @PrimaryKey(autoGenerate = true)
    val BankAccountID: Int = 0,
    val BankName: String,
    val AccountNumber: String,
    val ExpiryDate: String,
    val AccountHolderName: String
)