package com.example.sdmenswear.Model.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey


@Entity(
    tableName = "Payments",
    foreignKeys = [
        ForeignKey(entity = Supplier::class, parentColumns = ["SupplierID"], childColumns = ["SupplierID"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = BankAccount::class, parentColumns = ["BankAccountID"], childColumns = ["BankAccountID"], onDelete = ForeignKey.SET_NULL),
//        ForeignKey(entity = EmptyCheck::class, parentColumns = ["CheckID"], childColumns = ["CheckID"], onDelete = ForeignKey.SET_NULL)
    ]
)
data class Payment(
    @PrimaryKey(autoGenerate = true) val PaymentID: Int = 0,
    val SupplierID: Int,
    val PaymentMode: String,
    val Amount: Int,
    val PaymentDate: String,
    val BankAccountID: Int? = null,
    val CheckNo: String? = null,
    val SupplierName : String,
    val BankName : String
)



