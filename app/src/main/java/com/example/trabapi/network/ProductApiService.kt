package com.example.trabapi.network

import com.example.trabapi.model.Product
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApiService {
    @GET("product")
    fun getProducts(): Call<List<Product>>

    @POST("product")
    fun createProduct(@Body product: Product): Call<Product>

    @PUT("product/{id}")
    fun updateProduct(@Path("id") id: String, @Body product: Product): Call<Product>

    @DELETE("product/{id}")
    fun deleteProduct(@Path("id") id: String): Call<Void>
}