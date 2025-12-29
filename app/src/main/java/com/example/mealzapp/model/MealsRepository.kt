package com.example.mealzapp.model

import com.example.mealzapp.model.api.MealsWebService
import com.example.mealzapp.model.response.MealCategoriesResponses
import com.example.mealzapp.model.response.MealResponse
import okhttp3.Callback
import retrofit2.Call
import retrofit2.Response

class MealsRepository(private val webService: MealsWebService = MealsWebService()) {

    private var cachedMeals = listOf<MealResponse>()

    suspend fun getMeals() : MealCategoriesResponses {
        val response = webService.getMeals()
        cachedMeals = response.categories
        return response

    }

    fun getMeal(id: String): MealResponse? {
        return cachedMeals.firstOrNull {
            it.id == id
        }
    }

    companion object {
        @Volatile private var INSTANCE: MealsRepository? = null

        fun getInstance(): MealsRepository {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: MealsRepository().also { INSTANCE = it }
            }
        }
    }
}