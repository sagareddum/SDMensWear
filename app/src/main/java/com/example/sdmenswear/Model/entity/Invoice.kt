package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "Invoices",
    foreignKeys = [ForeignKey(entity = Supplier::class, parentColumns = ["SupplierID"], childColumns = ["SupplierID"], onDelete = ForeignKey.CASCADE)]
)
data class Invoice(
    @PrimaryKey(autoGenerate = true) val InvoiceID: Int = 0,
    val SupplierID: Int,
    val InvoiceNumber: String,
    val InvoiceDate: String,
    val Amount: Int,
    val PaymentStatus: String = "Pending",
    val PaymentReminderDays: Int = 45,
    val SupplierName : String
)