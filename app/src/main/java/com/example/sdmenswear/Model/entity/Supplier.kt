package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Suppliers")
data class Supplier(
    @PrimaryKey(autoGenerate = true) val SupplierID: Int = 0,
    val Name: String,
    val Address: String?,
    val City: String?,
    val Phone: String?,
    val OpeningBalance: Int,
    val RemainingAmount: Int,
    val BankAccountNumber: String?,
    val BankName: String?
)

