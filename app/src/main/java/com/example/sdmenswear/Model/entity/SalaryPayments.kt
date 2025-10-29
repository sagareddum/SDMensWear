package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "salary_payments",
    foreignKeys = [ForeignKey(
        entity = Employee::class,
        parentColumns = ["employee_id"],
        childColumns = ["employee_id"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index(value = ["employee_id", "year", "month"], unique = true)]
)
data class SalaryPayment(
    @PrimaryKey(autoGenerate = true) val payment_id: Int = 0,
    val employee_id: Int,
    val year: Int,
    val month: Int,
    val total_days: Int,
    val present_days: Int,
    val calculated_salary: Double,
    val advance_deducted: Double = 0.0,
    val net_salary: Double,
    val paid: Boolean = false,
    val payment_date: String? = null
)
