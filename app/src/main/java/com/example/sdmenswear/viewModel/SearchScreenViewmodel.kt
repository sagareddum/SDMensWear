package com.example.sdmenswear.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SearchScreenViewmodel @Inject constructor(
    private val repository: AppRepository
) : ViewModel(){

    private val _items = MutableLiveData<List<Any>>()
    val items: LiveData<List<Any>> get() = _items

    fun loadSuppliers() {
        _items.value = repository.allSuppliers.value
    }

    fun loadInvoices() {
        _items.value = repository.allInvoices.value

    }

    fun loadCards(){
        _items.value = repository.allBankAccounts.value

    }

//    fun loadEmptyChecks(){
//        _items.value = repository.allEmptyChecks.value
//    }


}