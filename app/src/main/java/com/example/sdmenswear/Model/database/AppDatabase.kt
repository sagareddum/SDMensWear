package com.example.sdmenswear.Model.database

import androidx.room.Database
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.Model.dao.SupplierDao
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.BankAccount
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.sdmenswear.Model.dao.AdvanceDao
import com.example.sdmenswear.Model.dao.BankAccountDao
import com.example.sdmenswear.Model.dao.DebitNoteDao
import com.example.sdmenswear.Model.dao.InvoiceDao
import com.example.sdmenswear.Model.dao.PaymentDao
import com.example.sdmenswear.Model.entity.Advance
import com.example.sdmenswear.Model.entity.AttendanceMonthly
import com.example.sdmenswear.Model.entity.Employee
import com.example.sdmenswear.Model.entity.SalaryPayment
import com.example.sdmenswear.Model.entity.Shop
import com.example.sdmenswear.Model.dao.AttendanceDao
import com.example.sdmenswear.Model.dao.EmployeeDao
import com.example.sdmenswear.Model.dao.SalaryPaymentDao
import com.example.sdmenswear.Model.dao.ShopDao

@Database(
    entities = [
        Supplier::class,
        Invoice::class,
        Payment::class,
        DebitNote::class,
        BankAccount::class,
        Advance::class ,
        AttendanceMonthly::class,
        Employee::class,
        SalaryPayment::class,
        Shop::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun supplierDao(): SupplierDao
    abstract fun invoiceDao(): InvoiceDao
    abstract fun paymentDao(): PaymentDao
    abstract fun debitNoteDao(): DebitNoteDao
    abstract fun bankAccountDao(): BankAccountDao
    abstract fun advanceDao(): AdvanceDao
    abstract fun attendanceDao(): AttendanceDao
    abstract fun employeeDao(): EmployeeDao
    abstract fun salaryPaymentDao(): SalaryPaymentDao
    abstract fun shopDao(): ShopDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cloth_store_db4"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
