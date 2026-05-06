package com.example.donutapp.presentation.home

import androidx.lifecycle.ViewModel
import com.example.donutapp.presentation.util.Categories
import com.example.donutapp.presentation.util.getFeaturedData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor() : ViewModel() {
    private val _categories = MutableStateFlow<List<Categories>>(emptyList())
    val categories: StateFlow<List<Categories>> = _categories

    init {
        getFeatured()
    }

    fun getFeatured(){
        _categories.value = getFeaturedData()
    }

}


