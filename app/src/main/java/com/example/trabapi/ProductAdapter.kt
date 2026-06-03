package com.example.trabapi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.trabapi.model.Product

class ProductAdapter(
    private val clickListener: OnProductClickListener
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    private var productList: List<Product> = ArrayList()

    interface OnProductClickListener {
        fun onItemClick(product: Product)
        fun onDeleteClick(product: Product)
    }

    fun updateList(newList: List<Product>?) {
        this.productList = newList ?: ArrayList()
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.product_item, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        holder.txtNotificationName.text = product.name
        holder.txtNotificationPrice.text = String.format("R$ %.2f", product.price)

        holder.itemView.setOnClickListener { clickListener.onItemClick(product) }
        holder.btnDelete.setOnClickListener { clickListener.onDeleteClick(product) }
    }

    override fun getItemCount(): Int = productList.size

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNotificationName: TextView = itemView.findViewById(android.R.id.text1)
        val txtNotificationPrice: TextView = itemView.findViewById(android.R.id.text2)
        val btnDelete: ImageButton = itemView.findViewById(android.R.id.checkbox)
    }
}