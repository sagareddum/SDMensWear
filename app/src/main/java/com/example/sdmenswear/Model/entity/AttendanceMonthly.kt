package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "attendance_monthly",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = ["employee_id"],
        childColumns = ["employee_id"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["employee_id", "year", "month"], unique = true)]
)
data class AttendanceMonthly(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val employee_id: Int,
    val year: Int,
    val month: Int,
    val attendance_string: String
)
