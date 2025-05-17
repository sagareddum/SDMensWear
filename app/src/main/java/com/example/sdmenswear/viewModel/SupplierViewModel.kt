package com.example.sdmenswear.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sdmenswear.Model.entity.DebitNote
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SupplierViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {


    private val _suppliers = MutableLiveData<List<Supplier>>()
    val suppliers: LiveData<List<Supplier>> get() = _suppliers

    private val _invoices = MutableLiveData<List<Invoice>>()
    val invoices: LiveData<List<Invoice>> get() = _invoices

    private val _payments = MutableLiveData<List<Payment>>()
    val payments: LiveData<List<Payment>> get() = _payments

    private val _returns = MutableLiveData<List<DebitNote>>()
    val returns: LiveData<List<DebitNote>> get() = _returns


    init {
        repository.allSuppliers.observeForever {
            _suppliers.postValue(it)
        }
        repository.allInvoices.observeForever {
            _invoices.postValue(it)
        }
        repository.allPayments.observeForever {
            _payments.postValue(it)
        }
        repository.allDebitNotes.observeForever {
            _returns.postValue(it)
        }
    }

    private val _selectedSupplier = MutableLiveData<Supplier?>()
    val selectedSupplier: LiveData<Supplier?> get() = _selectedSupplier

    fun updateSelectedSupplier(supplierId: Int?) = viewModelScope.launch {
        if(supplierId == null) _selectedSupplier.postValue(null)
        else _selectedSupplier.value = supplierId.let { repository.getSupplierById(supplierId) }
    }

    fun getInvoicesForSupplier(supplierId: Int) = viewModelScope.launch {
        _invoices.value = repository.getInvoicesForSupplier(supplierId)

    }

    fun getPaymentsForSupplier(supplierId: Int) = viewModelScope.launch {
        _payments.value = repository.getPaymentsForSupplier(supplierId)

    }

    fun getReturnsForSupplier(supplierId: Int) = viewModelScope.launch {
        _returns.value = repository.getReturnsForSupplier(supplierId)
    }


    fun insertSupplier ( supplier : Supplier ) = viewModelScope.launch {
        repository.insertSupplier(supplier)
    }

    fun updateSupplier ( supplier : Supplier ) = viewModelScope.launch {
        repository.updateSupplier(supplier)
        updateSelectedSupplier(supplier.SupplierID)
    }

    fun deleteSupplier ( supplier : Supplier ) = viewModelScope.launch {
        repository.deleteSupplier(supplier)
    }


}