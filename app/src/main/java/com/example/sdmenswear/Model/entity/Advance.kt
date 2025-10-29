package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "advances",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = ["employee_id"],
        childColumns = ["employee_id"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("employee_id")]
)
data class Advance(
    @PrimaryKey(autoGenerate = true) val advance_id: Int = 0,
    val employee_id: Int,
    val amount: Double,
    val reason: String?,
    val given_date: String? = null
)
