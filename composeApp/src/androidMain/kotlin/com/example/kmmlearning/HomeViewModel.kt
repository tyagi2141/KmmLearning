package com.example.kmmlearning

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dailynews.api.HomeRepository
import com.example.dailynews.data.Results
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.collections.plus

class HomeViewModel : ViewModel() {

    private val _user = MutableStateFlow<List<Results>>(listOf())
    val users = _user.asStateFlow()


    private val homeRepository: HomeRepository = HomeRepository()

    init {
        viewModelScope.launch {
            homeRepository.getUser().collect { user -> _user.update { it + user } }
        }
    }

}

