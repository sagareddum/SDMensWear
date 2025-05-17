package com.example.sdmenswear.viewModel

import com.example.sdmenswear.Model.entity.Supplier
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InvoiceViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _selectedInvoice = MutableLiveData<Invoice?>()
    val selectedInvoice: LiveData<Invoice?> get() = _selectedInvoice


    fun updateSelectedInvoice(invoice: Invoice?) {
        _selectedInvoice.value = invoice
    }


    fun insertInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.insertInvoice(invoice)
    }

    fun updateInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.updateInvoice(invoice)
    }

    fun deleteInvoice(invoice: Invoice) = viewModelScope.launch {
        repository.deleteInvoice(invoice)
    }

    fun insertDebitNote(debitNote: DebitNote) = viewModelScope.launch {
        repository.insertDebitNote(debitNote)
    }

    fun updateDebitNote(debitNote: DebitNote) = viewModelScope.launch {
        repository.updateDebitNote(debitNote)
    }

    fun deleteDebitNote(debitNote: DebitNote) = viewModelScope.launch {
        repository.deleteDebitNote(debitNote)
    }

}