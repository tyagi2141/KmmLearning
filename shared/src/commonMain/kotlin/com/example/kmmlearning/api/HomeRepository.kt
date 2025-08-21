package com.example.dailynews.api

import com.example.dailynews.data.RandomUser
import com.example.dailynews.data.Result
import com.example.dailynews.data.Results
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.coroutines.flow.flow

class HomeRepository {

    suspend fun getRandomUser(): RandomUser {
        val response = httpClient.get("https://randomuser.me/api/?page=1&results=20&seed=abc")
        return response.body()
    }

    fun getUser() = flow {
        emit(getRandomUser().results)
    }

    suspend fun getUserWithoutFlow(): ArrayList<Results> {
        return getRandomUser().results
    }
}