package com.example.sdmenswear.viewModel


import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sdmenswear.Model.entity.BankAccount
import com.example.sdmenswear.Model.repository.AppRepository
import kotlinx.coroutines.launch
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class BankAccountViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _bankAccounts = MutableLiveData<List<BankAccount>>()
    val bankAccounts: LiveData<List<BankAccount>> get() = _bankAccounts

    private val _selectedBankAccount = MutableLiveData<BankAccount?>()
    val selectedBankAccount: LiveData<BankAccount?> get() = _selectedBankAccount

    init {
        repository.allBankAccounts.observeForever {
            _bankAccounts.postValue(it)
        }
    }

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
}
