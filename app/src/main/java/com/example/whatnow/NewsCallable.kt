package com.example.whatnow

import retrofit2.Call
import retrofit2.http.GET

interface NewsCallable {

    @GET("v2/top-headlines?country=us&category=general&apiKey=5496df8c593d4bb0b7045bffd7897976&pageSize=30")
    fun getnews(): Call<News>
}