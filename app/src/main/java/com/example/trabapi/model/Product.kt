package com.example.trabapi.model

import com.google.gson.annotations.SerializedName

data class Product(
    val id: String? = null,
    @SerializedName("name") val name: String,
    @SerializedName("price") val price: Double
)