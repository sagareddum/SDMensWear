package com.example.sdmenswear.Model.repository

import com.example.sdmenswear.Model.database.AppDatabase
import com.example.sdmenswear.Model.entity.BankAccount
import com.example.sdmenswear.Model.entity.DebitNote
//import com.example.sdmenswear.Model.entity.EmptyCheck
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.Supplier


class AppRepository(private val db: AppDatabase) {

    // Supplier
    val allSuppliers = db.supplierDao().getAllSuppliers()
    suspend fun insertSupplier(supplier: Supplier) = db.supplierDao().insertSupplier(supplier)
    suspend fun updateSupplier(supplier: Supplier) = db.supplierDao().updateSupplier(supplier)
    suspend fun deleteSupplier(supplier: Supplier) = db.supplierDao().deleteSupplier(supplier)
    suspend fun getSupplierById(id: Int) = db.supplierDao().getSupplierById(id)
    suspend fun getInvoicesForSupplier(supplierId: Int) = db.invoiceDao().getInvoicesForSupplier(supplierId)
    suspend fun getPaymentsForSupplier(supplierId: Int) = db.paymentDao().getPaymentsForSupplier(supplierId)
    suspend fun getReturnsForSupplier(supplierId: Int) = db.debitNoteDao().getReturnsForSupplier(supplierId)
    suspend fun updateRemainingBalance(supplierId: Int, remainingBalance: Int) = db.supplierDao().updateRemainingBalance(supplierId, remainingBalance)
    suspend fun updateInvoices(invoice: List<Invoice>) = db.invoiceDao().updateInvoices(invoice)

    // Invoice
    suspend fun allInvoices() = db.invoiceDao().getAllInvoices()
    suspend fun insertInvoice(invoice: Invoice) = db.invoiceDao().insertInvoice(invoice)
    suspend fun updateInvoice(invoice: Invoice) = db.invoiceDao().updateInvoice(invoice)
    suspend fun deleteInvoice(invoice: Invoice) = db.invoiceDao().deleteInvoice(invoice)
    suspend fun getReturnsForInvoice(id: Int) = db.invoiceDao().getReturnsById(id)

    // Payment
    suspend fun allPayments() = db.paymentDao().getAllPayments()
    suspend fun insertPayment(payment: Payment) = db.paymentDao().insertPayment(payment)
    suspend fun updatePayment(payment: Payment) = db.paymentDao().updatePayment(payment)
    suspend fun deletePayment(payment: Payment) = db.paymentDao().deletePayment(payment)

    // Debit Notes
    suspend fun allDebitNotes() = db.debitNoteDao().getAllDebitNotes()
    suspend fun insertDebitNote(debitNote: DebitNote) = db.debitNoteDao().insertDebitNote(debitNote)
    suspend fun updateDebitNote(debitNote: DebitNote) = db.debitNoteDao().updateDebitNote(debitNote)
    suspend fun deleteDebitNote(debitNote: DebitNote) = db.debitNoteDao().deleteDebitNote(debitNote)

    // Bank Accounts
    val allBankAccounts = db.bankAccountDao().getAllBankAccounts()
    suspend fun insertBankAccount(account: BankAccount) = db.bankAccountDao().insertBankAccount(account)
    suspend fun updateBankAccount(account: BankAccount) = db.bankAccountDao().updateBankAccount(account)
    suspend fun deleteBankAccount(account: BankAccount) = db.bankAccountDao().deleteBankAccount(account)

    // Empty Checks
//    val allEmptyChecks = db.emptyCheckDao().getAllEmptyChecks()
//    suspend fun insertEmptyCheck(emptyCheck: EmptyCheck) = db.emptyCheckDao().insertEmptyCheck(emptyCheck)
//    suspend fun updateEmptyCheck(emptyCheck: EmptyCheck) = db.emptyCheckDao().updateEmptyCheck(emptyCheck)
//    suspend fun deleteEmptyCheck(emptyCheck: EmptyCheck) = db.emptyCheckDao().deleteEmptyCheck(emptyCheck)
}

