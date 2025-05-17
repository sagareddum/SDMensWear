package com.example.sdmenswear.viewModel

import androidx.lifecycle.ViewModel
import com.example.sdmenswear.Model.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {



}