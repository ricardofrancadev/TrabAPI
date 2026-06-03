package com.example.trabapi

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trabapi.model.Product
import com.example.trabapi.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity(), ProductAdapter.OnProductClickListener {

    private lateinit var editProductName: EditText
    private lateinit var editProductPrice: EditText
    private lateinit var btnSave: Button
    private lateinit var adapter: ProductAdapter
    private var selectedProduct: Product? = null

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editProductName = findViewById(R.id.editProductName)
        editProductPrice = findViewById(R.id.editProductPrice)
        btnSave = findViewById(R.id.btnSave)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = ProductAdapter(this)
        recyclerView.setAdapter(adapter)

        loadProducts()

        btnSave.setOnClickListener {
            val name = editProductName.text.toString()
            val priceStr = editProductPrice.text.toString()
            if (name.isNotEmpty() && priceStr.isNotEmpty()) {
                val price = priceStr.toDouble()
                val newProduct = Product(null, name, price)
                RetrofitClient.getApiService().createProduct(newProduct).enqueue(object : Callback<Product> {
                    override fun onResponse(call: Call<Product>, response: Response<Product>) {
                        if (response.isSuccessful) {
                            clearFields()
                            loadProducts()
                        }
                    }
                    override fun onFailure(call: Call<Product>, t: Throwable) {
                        Toast.makeText(this@MainActivity, "Erro ao salvar", Toast.LENGTH_SHORT).show()
                    }
                })
            }
        }
    }

    private fun loadProducts() {
        RetrofitClient.getApiService().getProducts().enqueue(object : Callback<List<Product>> {
            override fun onResponse(call: Call<List<Product>>, response: Response<List<Product>>) {
                if (response.isSuccessful && response.body() != null) {
                    adapter.updateList(response.body())
                }
            }
            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Erro ao carregar dados", Toast.LENGTH_SHORT).show()
            }
        })
    }

    override fun onItemClick(product: Product) {
        selectedProduct = product
        editProductName.setText(product.name)
        editProductPrice.setText(product.price.toString())
    }

    override fun onDeleteClick(product: Product) {
        RetrofitClient.getApiService().deleteProduct(product.id ?: "").enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    loadProducts()
                }
            }
            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Erro ao deletar", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun clearFields() {
        editProductName.setText("")
        editProductPrice.setText("")
    }
}