package com.example.sdmenswear.Model.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.sdmenswear.Model.entity.AttendanceMonthly

@Dao
interface AttendanceDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(attendance: AttendanceMonthly)

    @Query("SELECT * FROM attendance_monthly WHERE employee_id = :empId AND year = :year AND month = :month")
    suspend fun getAttendance(empId: Int, year: Int, month: Int): AttendanceMonthly?
}
