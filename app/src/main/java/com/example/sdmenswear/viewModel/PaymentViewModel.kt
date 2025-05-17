package com.example.sdmenswear.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sdmenswear.Model.entity.Invoice
import com.example.sdmenswear.Model.entity.Payment
import com.example.sdmenswear.Model.entity.Supplier
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class PaymentViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {
    
    private val _selectedPaymentModeid = MutableLiveData<Int?>()
    val selectedPaymentModeId: MutableLiveData<Int?> get() = _selectedPaymentModeid
    
    fun updateSelectedPaymentMode(id: Int?) {
        _selectedPaymentModeid.value = id
    }

    fun addPayment(payment: Payment) {
        viewModelScope.launch {
            repository.insertPayment(payment)
        }
    }

    fun updatePayment(payment: Payment) {
        viewModelScope.launch {
            repository.updatePayment(payment)
        }
    }

    fun deletePayment(payment: Payment) {
        viewModelScope.launch {
            repository.deletePayment(payment)
        }
    }

}