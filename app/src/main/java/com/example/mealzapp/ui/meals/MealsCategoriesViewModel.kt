package com.example.mealzapp.ui.meals

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mealzapp.model.MealsRepository
import com.example.mealzapp.model.response.MealResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class MealsCategoriesViewModel(val repository: MealsRepository = MealsRepository.getInstance()) : ViewModel() {
    private val TAG = "MealsCategoriesViewMode"
    val mealsState: MutableState<List<MealResponse>> = mutableStateOf(emptyList())
    val overflowStates = mutableStateMapOf<String, Boolean>()
    private val mealJob = Job() //custom scope  if we use viewmodel scope then we dont have to clear it
    val expandedStates = mutableStateMapOf<String, Boolean>()


    init {
        Log.i(TAG, "we are launching coroutine: ")  //1
        val scope = CoroutineScope(mealJob + Dispatchers.IO)

        viewModelScope.launch( Dispatchers.IO) {
            Log.i(TAG, "coroutine launched: ") //3
            val meals = getMeals()
            Log.i(TAG, "we recieved the async data: ") //4
            mealsState.value = meals
        }
        Log.i(TAG, "other work: ") //2
    }

    //when ever view model destroyed this method called if we use view model scope no need for clear
    override fun onCleared() {
        super.onCleared()
      //  mealJob.cancel()
    }

    fun toggleExpanded(id: String) {
        val current = expandedStates[id] ?: false
        expandedStates[id] = !current
    }

    fun isExpanded(id: String): Boolean {
        return expandedStates[id] ?: false
    }
    fun setOverflow(id: String, value: Boolean) {
        overflowStates[id] = value
    }
    suspend fun getMeals() :List<MealResponse> {
       return repository.getMeals().categories
    }
}