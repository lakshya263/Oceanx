package com.example.oceanx.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.oceanx.databinding.ActivityOrdersBinding

class OrdersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrdersBinding
    private lateinit var adapter: OrdersAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityOrdersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        setupBottomNav()
        setupTabs()
    }

    private fun setupRecyclerView() {
        adapter = OrdersAdapter(DummyData.orders)

        binding.rvOrders.layoutManager =
            LinearLayoutManager(this)

        binding.rvOrders.adapter = adapter
    }

    private fun setupBottomNav() {
        binding.bottomNavigation.selectedItemId = com.example.oceanx.R.id.nav_orders
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                com.example.oceanx.R.id.nav_home -> {
                    // Handle home
                    true
                }
                com.example.oceanx.R.id.nav_orders -> {
                    true
                }
                com.example.oceanx.R.id.nav_payments -> {
                    // Handle payments
                    true
                }
                com.example.oceanx.R.id.nav_account -> {
                    // Handle account
                    true
                }
                else -> false
            }
        }
    }

    private fun setupTabs() {
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("All Orders"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Completed"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Cancelled"))
        binding.tabLayout.addTab(binding.tabLayout.newTab().setText("Booked Again"))
    }
}