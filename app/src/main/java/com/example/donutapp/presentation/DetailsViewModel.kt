package com.example.donutapp.presentation

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.donutapp.data.Categories
import com.example.donutapp.data.getDonutsData
import com.example.donutapp.data.getFeaturedData
import com.example.donutapp.data.getHotDrinksData
import com.example.donutapp.data.getIcedDrinksData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _category = MutableStateFlow<Categories?>(null)
    val category: StateFlow<Categories?> = _category


    init {
        val id = savedStateHandle.get<String>("id") ?: ""
        getDetails(id)
    }

    fun getDetails(name: String) {
        viewModelScope.launch(Dispatchers.IO){
            val allCategories = getFeaturedData() + getHotDrinksData() + getIcedDrinksData() + getDonutsData()
            val category = allCategories.find { it.name == name }
            _category.emit(category)
        }
    }
}