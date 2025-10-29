package com.example.sdmenswear.Model.entity

import androidx.room.*

@Entity(tableName = "shops")
data class Shop(
    @PrimaryKey(autoGenerate = true) val shop_id: Int = 0,
    @ColumnInfo(name = "shop_name") val shopName: String,
    val location: String?,
    @ColumnInfo(defaultValue = "CURRENT_TIMESTAMP") val created_at: String? = null
)
