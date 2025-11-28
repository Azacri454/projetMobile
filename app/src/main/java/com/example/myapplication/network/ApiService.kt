package com.example.myapplication.network

import com.example.myapplication.model.ProductResponse
import retrofit2.http.GET

interface ApiService {
    @GET("products/category/beauty")
    suspend fun getBeautyProducts(): ProductResponse

    @GET("products/category/fragrances")
    suspend fun getFragrances(): ProductResponse

    @GET("products/category/skin-care")
    suspend fun getSkinCare(): ProductResponse
}
