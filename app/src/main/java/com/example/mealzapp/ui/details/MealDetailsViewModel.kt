package com.example.mealzapp.ui.details

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.example.mealzapp.model.MealsRepository
import com.example.mealzapp.model.response.MealResponse

class MealDetailsViewModel(private val saveStateHandle: SavedStateHandle): ViewModel() {
    var mealState = mutableStateOf<MealResponse?>(null)
    val repository: MealsRepository = MealsRepository.getInstance()
    init {
        val mealId = saveStateHandle.get<String>("meal_category_id") ?: ""
        mealState.value = repository.getMeal(mealId)
    }
}