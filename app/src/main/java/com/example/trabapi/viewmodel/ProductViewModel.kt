package com.example.trabapi.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.trabapi.model.Product
import com.example.trabapi.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> get() = _products

    // 1. GET - Buscar todos os produtos
    fun fetchProducts() {
        RetrofitClient.getApiService().getProducts().enqueue(object : Callback<List<Product>> {
            override fun onResponse(call: Call<List<Product>>, response: Response<List<Product>>) {
                if (response.isSuccessful) {
                    _products.value = response.body()
                }
            }
            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                // Falha silenciosa
            }
        })
    }

    // 2. POST - Adicionar produto
    fun addProduct(newProduct: Product, onResult: (Boolean) -> Unit) {
        RetrofitClient.getApiService().createProduct(newProduct).enqueue(object : Callback<Product> {
            override fun onResponse(call: Call<Product>, response: Response<Product>) {
                if (response.isSuccessful) {
                    fetchProducts()
                    onResult(true)
                } else {
                    onResult(false)
                }
            }
            override fun onFailure(call: Call<Product>, t: Throwable) {
                onResult(false)
            }
        })
    }

    // 3. PUT - Atualizar produto
    fun updateProduct(id: String, updatedProduct: Product, onResult: (Boolean) -> Unit) {
        RetrofitClient.getApiService().updateProduct(id, updatedProduct).enqueue(object : Callback<Product> {
            override fun onResponse(call: Call<Product>, response: Response<Product>) {
                if (response.isSuccessful) {
                    fetchProducts()
                    onResult(true)
                } else {
                    onResult(false)
                }
            }
            override fun onFailure(call: Call<Product>, t: Throwable) {
                onResult(false)
            }
        })
    }

    // 4. DELETE - Deletar produto
    fun deleteProduct(id: String, onResult: (Boolean) -> Unit) {
        RetrofitClient.getApiService().deleteProduct(id).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    fetchProducts()
                    onResult(true)
                } else {
                    onResult(false)
                }
            }
            override fun onFailure(call: Call<Void>, t: Throwable) {
                onResult(false)
            }
        })
    }
}