package com.example.sdmenswear.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sdmenswear.Model.entity.BankAccount
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    // ========================================
    // SUPPLIER RELATED PROPERTIES
    // ========================================
    private val _suppliers = MutableLiveData<List<Supplier>>()
    val suppliers: LiveData<List<Supplier>> get() = _suppliers

    private val _selectedSupplier = MutableLiveData<Supplier?>()
    val selectedSupplier: LiveData<Supplier?> get() = _selectedSupplier

    private val _selectedSupplierOB = MutableLiveData<Int?>()
    val selectedSupplierOB: LiveData<Int?> get() = _selectedSupplierOB

    private val _selectedSupplierRB = MutableLiveData<Int?>()
    val selectedSupplierRB: LiveData<Int?> get() = _selectedSupplierRB

    private val _supplierSaved = MutableLiveData(false)
    val supplierSaved: LiveData<Boolean> get() = _supplierSaved

    // ========================================
    // INVOICE RELATED PROPERTIES
    // ========================================
    private val _invoices = MutableLiveData<List<Invoice>>()
    val invoices: LiveData<List<Invoice>> get() = _invoices

    private val _selectedInvoice = MutableLiveData<Invoice?>()
    val selectedInvoice: LiveData<Invoice?> get() = _selectedInvoice

    private val _invoiceSaved = MutableLiveData(false)
    val invoiceSaved: LiveData<Boolean> get() = _invoiceSaved

    // ========================================
    // PAYMENT RELATED PROPERTIES
    // ========================================
    private val _payments = MutableLiveData<List<Payment>>()
    val payments: LiveData<List<Payment>> get() = _payments

    private val _selectedPaymentModeType = MutableLiveData("Online")
    val selectedPaymentModeType: MutableLiveData<String> get() = _selectedPaymentModeType

    // ========================================
    // DEBIT NOTE/RETURNS RELATED PROPERTIES
    // ========================================
    private val _returns = MutableLiveData<List<DebitNote>>()
    val returns: LiveData<List<DebitNote>> get() = _returns

    // ========================================
    // BANK ACCOUNT RELATED PROPERTIES
    // ========================================
    private val _bankAccounts = MutableLiveData<List<BankAccount>>()
    val bankAccounts: LiveData<List<BankAccount>> get() = _bankAccounts

    private val _selectedBankAccount = MutableLiveData<BankAccount?>()
    val selectedBankAccount: LiveData<BankAccount?> get() = _selectedBankAccount

    // ========================================
    // SEARCH RELATED PROPERTIES
    // ========================================
    private val _searchItems = MutableLiveData<List<Any>>()
    val searchItems: LiveData<List<Any>> get() = _searchItems

    // ========================================
    // HOME SCREEN RELATED PROPERTIES
    // ========================================
    private val _recentActivity = MutableLiveData<List<RecentActivityItem>>()
    val recentActivity: LiveData<List<RecentActivityItem>> get() = _recentActivity

    private val _greeting = MutableLiveData<String>()
    val greeting: LiveData<String> get() = _greeting

    private val _formattedDate = MutableLiveData<String>()
    val formattedDate: LiveData<String> get() = _formattedDate

    private val _haveSuppliers = MutableLiveData<Boolean>()
    val haveSuppliers: LiveData<Boolean> get() = _haveSuppliers

    private val _haveBankAccounts = MutableLiveData<Boolean>()
    val haveBankAccounts: LiveData<Boolean> get() = _haveBankAccounts

    // ========================================
    // REMINDER CARD RELATED PROPERTIES
    // ========================================
    private val _pendingInvoicesCount = MutableLiveData<Int>()
    val pendingInvoicesCount: LiveData<Int> get() = _pendingInvoicesCount

    private val _pendingInvoicesDueWithin10Days = MutableLiveData<List<Invoice>>()
    val pendingInvoicesDueWithin10Days: LiveData<List<Invoice>> get() = _pendingInvoicesDueWithin10Days

    init {
        // Initialize repository observers
        repository.allSuppliers.observeForever {
            _suppliers.postValue(it)
            _haveSuppliers.postValue(it.isNotEmpty())
        }

        repository.allBankAccounts.observeForever {
            _bankAccounts.postValue(it)
            _haveBankAccounts.postValue(it.isNotEmpty())
            Log.d("MainViewModel", "Bank Accounts: $it")
        }

        // Initialize home screen data
        updateGreeting()
        updateCurrentDate()
    }

    // ========================================
    // SUPPLIER FUNCTIONS
    // ========================================
    fun resetSupplierSaved() {
        _supplierSaved.value = false
    }

    fun updateSelectedSupplier(supplierId: Int?) = viewModelScope.launch {
        if (supplierId == null) {
            _selectedSupplier.postValue(null)
            _selectedSupplierOB.postValue(null)
            _selectedSupplierRB.postValue(null)
        } else {
            val supplier = repository.getSupplierById(supplierId)
            _selectedSupplier.value = supplier
            getInvoicesForSupplier(supplierId)
            getReturnsForSupplier(supplierId)
            getPaymentsForSupplier(supplierId)
            if (supplier != null) {
                _selectedSupplierOB.postValue(supplier.OpeningBalance)
                _selectedSupplierRB.postValue(supplier.RemainingAmount)
            }
        }
    }

    fun updateRemainingBalance(supplierId: Int, remainingAmount: Int) {
        viewModelScope.launch {
            repository.updateRemainingBalance(
                supplierId = supplierId,
                remainingBalance = remainingAmount
            )
            refreshInvoices(supplierId = supplierId)
            updateSelectedSupplier(supplierId)
        }
    }

    fun refreshInvoices(supplierId: Int) = viewModelScope.launch {
        val supplier = repository.getSupplierById(supplierId)
        val remaining = supplier?.RemainingAmount

        val invoices = repository.getInvoicesForSupplier(supplierId).sortedBy { it.InvoiceDate }

        val totalAmount = invoices.sumOf { it.Amount }
        val totalPaid = totalAmount - remaining!!
        var paidRemaining = totalPaid
        Log.d("MainViewModel", "totalAmount: $totalAmount, totalPaid: $totalPaid, remaining: $remaining")

        val updatedInvoices = invoices.map { invoice ->
            val status: String
            when {
                paidRemaining >= invoice.Amount -> {
                    status = "Complete"
                    paidRemaining -= invoice.Amount
                }
                paidRemaining > 0 -> {
                    status = "Partially Paid"
                    paidRemaining = 0
                }
                else -> {
                    status = "Pending"
                }
            }

            invoice.copy(PaymentStatus = status)
        }

        repository.updateInvoices(updatedInvoices)
        getInvoicesForSupplier(supplierId = supplierId)
    }

    fun insertSupplier(supplier: Supplier) = viewModelScope.launch {
        repository.insertSupplier(supplier)
        _supplierSaved.value = true
    }

    fun updateSupplier(supplier: Supplier) = viewModelScope.launch {
        repository.updateSupplier(supplier)
        updateSelectedSupplier(supplier.SupplierID)
        refreshInvoices(supplier.SupplierID)
        _supplierSaved.value = true
    }

    fun deleteSupplier(supplier: Supplier) = viewModelScope.launch {
        repository.deleteSupplier(supplier)
    }

    // ========================================
    // INVOICE FUNCTIONS
    // ========================================
    fun resetInvoiceSaved(value: Boolean) {
        _invoiceSaved.value = value
    }

    fun updateSelectedInvoice(invoice: Invoice?) {
        _selectedInvoice.value = invoice
    }

    fun getInvoicesForSupplier(supplierId: Int) = viewModelScope.launch {
        _invoices.value = repository.getInvoicesForSupplier(supplierId)
    }

    fun getReturnsForInvoice(invoiceId: Int) = viewModelScope.launch {
        _returns.value = repository.getReturnsForInvoice(invoiceId)
    }

    suspend fun refreshReturns(invoiceId: Int) {
        _returns.value = repository.getReturnsForInvoice(invoiceId)
    }

    fun insertInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.insertInvoice(invoice)
        _invoiceSaved.value = true
    }

    fun updateInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.updateInvoice(invoice)
        _invoiceSaved.value = true
    }

    fun deleteInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.deleteInvoice(invoice)
    }

    // ========================================
    // PAYMENT FUNCTIONS
    // ========================================
    fun updateSelectedPaymentMode(type: String) {
        _selectedPaymentModeType.value = type
    }

    fun getPaymentsForSupplier(supplierId: Int) = viewModelScope.launch {
        _payments.value = repository.getPaymentsForSupplier(supplierId)
    }

    fun addPayment(payment: Payment) = viewModelScope.launch {
        repository.insertPayment(payment)
    }

    fun updatePayment(payment: Payment) = viewModelScope.launch {
        repository.updatePayment(payment)
    }

    fun deletePayment(payment: Payment) = viewModelScope.launch {
        repository.deletePayment(payment)
    }

    // ========================================
    // DEBIT NOTE/RETURNS FUNCTIONS
    // ========================================
    fun getReturnsForSupplier(supplierId: Int) = viewModelScope.launch {
        _returns.value = repository.getReturnsForSupplier(supplierId)
    }

    suspend fun insertDebitNote(debitNote: DebitNote) {
        repository.insertDebitNote(debitNote)
        refreshReturns(debitNote.InvoiceID)
    }

    fun updateDebitNote(debitNote: DebitNote) = viewModelScope.launch {
        repository.updateDebitNote(debitNote)
    }

    fun deleteDebitNote(debitNote: DebitNote) = viewModelScope.launch {
        repository.deleteDebitNote(debitNote)

    }

    // ========================================
    // BANK ACCOUNT FUNCTIONS
    // ========================================
    fun setSelectedBankAccount(account: BankAccount?) {
        _selectedBankAccount.value = account
    }

    fun updateBankAccount(account: BankAccount) = viewModelScope.launch {
        repository.updateBankAccount(account)
    }

    fun insertBankAccount(account: BankAccount) = viewModelScope.launch {
        repository.insertBankAccount(account)
    }

    fun deleteBankAccount(account: BankAccount) = viewModelScope.launch {
        repository.deleteBankAccount(account)
    }

    // ========================================
    // SEARCH FUNCTIONS
    // ========================================
    fun loadSuppliers() {
        _searchItems.value = repository.allSuppliers.value
    }

    suspend fun loadInvoices() {
        _searchItems.value = repository.allInvoices()
    }

    fun loadCards() {
        _searchItems.value = repository.allBankAccounts.value
    }

    // ========================================
    // HOME SCREEN FUNCTIONS
    // =======================================

    fun updateGreeting() {
        val hour = LocalTime.now().hour
        val greetingPrefix = when (hour) {
            in 5..11 -> "Good Morning"
            in 12..16 -> "Good Afternoon"
            else -> "Good Evening"
        }
        _greeting.value = "$greetingPrefix, Bhaskar "
    }

    private fun updateCurrentDate() {
        val currentDate = LocalDate.now()
        val formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM", Locale.getDefault())
        _formattedDate.value = currentDate.format(formatter)
    }

    fun loadRecentActivity() {
        viewModelScope.launch {
            val invoicesDeferred = async { repository.allInvoices() }
            val paymentsDeferred = async { repository.allPayments() }
            val debitNotesDeferred = async { repository.allDebitNotes() }

            val invoicesList = invoicesDeferred.await()
            val paymentsList = paymentsDeferred.await()
            val debitNotesList = debitNotesDeferred.await()

            val allActivities = mutableListOf<RecentActivityItem>()

            allActivities += invoicesList.map {
                RecentActivityItem.InvoiceItem(it)
            }

            allActivities += paymentsList.map {
                RecentActivityItem.PaymentItem(it)
            }

            allActivities += debitNotesList.map {
                RecentActivityItem.DebitNoteItem(it)
            }

            val sortedActivities = allActivities.sortedByDescending { it.date }

            _recentActivity.value = sortedActivities
        }
    }

    // ========================================
    // REMINDER CARD FUNCTIONS
    // ========================================
    fun loadPendingInvoicesDueWithin10Days() {
        viewModelScope.launch {
            try {
                val allInvoices = repository.allInvoices()
                val currentDate = LocalDate.now()
                val targetDate = currentDate.plusDays(10)

                val pendingInvoicesDueWithin10Days = allInvoices.filter { invoice ->
                    // Only consider pending invoices
                    invoice.PaymentStatus == "Pending" &&
                    try {
                        // Parse invoice date
                        val invoiceDate = LocalDate.parse(invoice.InvoiceDate, formatter)
                        // Calculate due date (invoice date + payment reminder days)
                        val dueDate = invoiceDate.plusDays(invoice.PaymentReminderDays.toLong())
                        // Check if due date is within next 10 days
                        dueDate.isAfter(currentDate.minusDays(1)) && dueDate.isBefore(targetDate.plusDays(1))
                    } catch (e: Exception) {
                        Log.e("MainViewModel", "Error parsing date for invoice ${invoice.InvoiceNumber}: ${e.message}")
                        false
                    }
                }

                _pendingInvoicesDueWithin10Days.value = pendingInvoicesDueWithin10Days
                _pendingInvoicesCount.value = pendingInvoicesDueWithin10Days.size

                Log.d("MainViewModel", "Found ${pendingInvoicesDueWithin10Days.size} pending invoices due within 10 days")

            } catch (e: Exception) {
                Log.e("MainViewModel", "Error loading pending invoices: ${e.message}")
                _pendingInvoicesDueWithin10Days.value = emptyList()
                _pendingInvoicesCount.value = 0
            }
        }
    }
}

// ========================================
// RECENT ACTIVITY SEALED CLASS
// ========================================
private val formatter = DateTimeFormatter.ofPattern("dd/M/yyyy")

sealed class RecentActivityItem(val date: LocalDate) {
    data class InvoiceItem(val invoice: Invoice) : RecentActivityItem(
        LocalDate.parse(invoice.InvoiceDate, formatter)
    )

    data class PaymentItem(val payment: Payment) : RecentActivityItem(
        LocalDate.parse(payment.PaymentDate, formatter)
    )

    data class DebitNoteItem(val debitNote: DebitNote) : RecentActivityItem(
        LocalDate.parse(debitNote.DebitNoteDate, formatter)
    )
}