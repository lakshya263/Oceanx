package com.example.oceanx.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.oceanx.databinding.ItemOrderBinding
import com.example.oceanx.model.Order

class OrdersAdapter(private val orders: List<Order>) :
    RecyclerView.Adapter<OrdersAdapter.OrderViewHolder>() {

    class OrderViewHolder(val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        with(holder.binding) {
            tvVehicleName.text = order.vehicleName
            tvOrderDetails.text = order.dateTime + " | Order ID: " + order.id
            tvAmount.text = order.amount
            tvPickupAddress.text = order.pickupAddress
            tvDropAddress.text = order.dropAddress
            tvStatus.text = order.status
        }
    }

    override fun getItemCount() = orders.size
}