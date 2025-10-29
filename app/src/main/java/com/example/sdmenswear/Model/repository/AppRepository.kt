package com.example.sdmenswear.Model.repository

import com.example.sdmenswear.Model.database.AppDatabase
import com.example.sdmenswear.Model.entity.Advance
import com.example.sdmenswear.Model.entity.AttendanceMonthly
import com.example.sdmenswear.Model.entity.BankAccount
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Employee
//import com.example.sdmenswear.Model.entity.EmptyCheck
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.SalaryPayment
import com.example.sdmenswear.Model.entity.Shop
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


    // Shops
    val allShops = db.shopDao().getAllShops()
    suspend fun insertShop(shop: Shop) = db.shopDao().insert(shop)
    suspend fun updateShop(shop: Shop) = db.shopDao().update(shop)
    suspend fun deleteShop(shop: Shop) = db.shopDao().delete(shop)

    // Salary
    fun getSalaryByEmployee(empId: Int) = db.salaryPaymentDao().getSalaryByEmployee(empId)
    suspend fun insertSalary(salary: SalaryPayment) = db.salaryPaymentDao().insert(salary)
    suspend fun markAsPaid(id: Int, date: String) = db.salaryPaymentDao().markAsPaid(id, date)

    // Advances
    fun getAdvancesByEmployee(empId: Int) = db.advanceDao().getAdvancesByEmployee(empId)
    suspend fun insertAdvance(advance: Advance) = db.advanceDao().insert(advance)

    // Attendance
    suspend fun insertAttendance(attendance: AttendanceMonthly) = db.attendanceDao().insert(attendance)
    suspend fun getAttendance(empId: Int, year: Int, month: Int) = db.attendanceDao().getAttendance(empId, year, month)

    // Employee
    fun getEmployeesByShop(shopId: Int) = db.employeeDao().getEmployeesByShop(shopId)
    suspend fun insertEmployee(employee: Employee) = db.employeeDao().insert(employee)
    suspend fun updateEmployee(employee: Employee) = db.employeeDao().update(employee)
    suspend fun deactivateEmployee(id: Int) = db.employeeDao().deactivateEmployee(id)

}

