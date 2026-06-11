package com.example.a209110_nurfarhanahbintimislan_nazatulaini_project2.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface QuoteApiService {

    @GET("quotes/random")
    suspend fun getQuote(): QuoteResponse
}

object QuoteRetrofitInstance {

    //https://dummyjson.com/quotes/random
    private const val BASE_URL = "https://dummyjson.com/"

    val api: QuoteApiService by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(QuoteApiService::class.java)
    }
}