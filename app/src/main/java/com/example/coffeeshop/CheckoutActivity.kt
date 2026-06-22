package com.example.coffeeshop

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CheckoutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checkout)

        // Receive cart items passed from MainActivity
        val names   = intent.getStringArrayListExtra("names") ?: arrayListOf()
        val prices  = intent.getIntegerArrayListExtra("prices") ?: arrayListOf()
        val emojis  = intent.getStringArrayListExtra("emojis") ?: arrayListOf()

        // Rebuild MenuItem list
        val cartItems = names.mapIndexed { i, name ->
            MenuItem(name, "", prices[i], emojis[i], "")
        }

        val total = prices.sum()

        // Setup RecyclerView
        val recycler = findViewById<RecyclerView>(R.id.recyclerCheckout)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = CheckoutAdapter(cartItems)

        // Show total
        findViewById<TextView>(R.id.tvTotal).text = "R $total"

        // Back button
        findViewById<TextView>(R.id.btnBack).setOnClickListener { finish() }

        // Place order
        findViewById<Button>(R.id.btnPlaceOrder).setOnClickListener {
            Toast.makeText(this, "🎉 Order placed! Total: R $total", Toast.LENGTH_LONG).show()
            finish()
        }
    }
}