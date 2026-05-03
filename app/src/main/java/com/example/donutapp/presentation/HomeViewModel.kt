package com.example.donutapp.presentation

import androidx.lifecycle.ViewModel
import com.example.donutapp.data.Categories
import com.example.donutapp.data.Featured
import com.example.donutapp.data.getDonutsData
import com.example.donutapp.data.getFeaturedData
import com.example.donutapp.data.getHotDrinksData
import com.example.donutapp.data.getIcedDrinksData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(): ViewModel() {
    private val _featured = MutableStateFlow<List<Featured>>(emptyList())
    val featured: StateFlow<List<Featured>> = _featured


    init {
        getFeatured()
    }

    fun getFeatured(){
        _featured.value = getFeaturedData()
    }

}


