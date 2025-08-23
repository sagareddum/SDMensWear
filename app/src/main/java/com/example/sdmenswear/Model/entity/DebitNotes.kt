package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "DebitNotes",
    foreignKeys = [ForeignKey(entity = Invoice::class, parentColumns = ["InvoiceID"], childColumns = ["InvoiceID"], onDelete = ForeignKey.CASCADE)]
)
data class DebitNote(
    @PrimaryKey(autoGenerate = true)
    val DebitNoteID: Int = 0,
    val InvoiceID: Int,
    val ReturnNumber: String,
    val DebitNoteDate: String,
    val Amount: Int,
    val TransportNumber: String,
    val TransportDate: String,
    val TransportName: String,
    val SupplierName : String
)
