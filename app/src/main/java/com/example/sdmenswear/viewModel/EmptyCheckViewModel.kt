package com.example.sdmenswear.viewModel

//import androidx.lifecycle.LiveData
//import androidx.lifecycle.MutableLiveData
//import androidx.lifecycle.ViewModel
//import androidx.lifecycle.viewModelScope
//import com.example.sdmenswear.Model.entity.EmptyCheck
//import com.example.sdmenswear.Model.repository.AppRepository
//import dagger.hilt.android.lifecycle.HiltViewModel
//import kotlinx.coroutines.launch
//import javax.inject.Inject
//
//@HiltViewModel
//class EmptyCheckViewModel @Inject constructor(
//    private val repository: AppRepository
//) : ViewModel() {
//
//    private val _emptyChecks = MutableLiveData<List<EmptyCheck>>()
//    val emptyChecks: LiveData<List<EmptyCheck>> get() = _emptyChecks
//
//    private val _selectedEmptyCheck = MutableLiveData<EmptyCheck?>()
//    val selectedEmptyCheck: LiveData<EmptyCheck?> get() = _selectedEmptyCheck
//
//    init {
//        repository.allEmptyChecks.observeForever {
//            _emptyChecks.postValue(it)
//        }
//    }
//
//    fun setSelectedEmptyCheck(check: EmptyCheck?) {
//        _selectedEmptyCheck.value = check
//    }
//
//    fun updateEmptyCheck(check: EmptyCheck) = viewModelScope.launch {
//        repository.updateEmptyCheck(check)
//    }
//
//    fun insertEmptyCheck(check: EmptyCheck) = viewModelScope.launch {
//        repository.insertEmptyCheck(check)
//    }
//
//    fun deleteEmptyCheck(check: EmptyCheck) = viewModelScope.launch {
//        repository.deleteEmptyCheck(check)
//    }
//}
