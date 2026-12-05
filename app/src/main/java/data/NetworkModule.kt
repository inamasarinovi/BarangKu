package com.example.barangku.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

private const val BASE_URL =
    "https://jsonplaceholder.typicode.com/"

object NetworkModule {

    val api: PostApiService = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(PostApiService::class.java)
}
