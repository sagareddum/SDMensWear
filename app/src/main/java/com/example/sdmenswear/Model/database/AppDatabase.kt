package com.example.sdmenswear.Model.database

import androidx.room.Database
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.Model.dao.SupplierDao
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.BankAccount
//import com.example.sdmenswear.Model.entity.EmptyCheck
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.sdmenswear.Model.dao.BankAccountDao
import com.example.sdmenswear.Model.dao.DebitNoteDao
//import com.example.sdmenswear.Model.dao.EmptyCheckDao
import com.example.sdmenswear.Model.dao.InvoiceDao
import com.example.sdmenswear.Model.dao.PaymentDao


@Database(
    entities = [
        Supplier::class, Invoice::class, Payment::class,
        DebitNote::class,
        BankAccount::class
//        EmptyCheck::class
    ],
    version = 3,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun supplierDao(): SupplierDao
    abstract fun invoiceDao(): InvoiceDao
    abstract fun paymentDao(): PaymentDao
    abstract fun debitNoteDao(): DebitNoteDao
    abstract fun bankAccountDao(): BankAccountDao
//    abstract fun emptyCheckDao(): EmptyCheckDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cloth_store_db3"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
