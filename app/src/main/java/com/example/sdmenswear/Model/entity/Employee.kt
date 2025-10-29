package com.example.sdmenswear.Model.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "employees",
    foreignKeys = [ForeignKey(
        entity = Shop::class,
        parentColumns = ["shop_id"],
        childColumns = ["shop_id"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("shop_id")]
)
data class Employee(
    @PrimaryKey(autoGenerate = true) val employee_id: Int = 0,
    val shop_id: Int,
    val name: String,
    val phone: String?,
    val address: String?,
    val join_date: String?,
    val base_salary: Double,
    val is_active: Boolean = true
)
