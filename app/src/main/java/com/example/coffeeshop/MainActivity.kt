package com.example.coffeeshop

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val cart = mutableListOf<MenuItem>()

    private val menuItems = listOf(
        MenuItem("Espresso",    "Rich & bold",      28, "☕", "Hot"),
        MenuItem("Cappuccino",  "Frothy & warm",    38, "🍵", "Hot"),
        MenuItem("Iced Coffee", "Smooth & cold",    42, "🧋", "Cold"),
        MenuItem("Croissant",   "Buttery & flaky",  30, "🥐", "Food"),
        MenuItem("Mocha",       "Choc & coffee",    44, "🫙", "Hot"),
        MenuItem("Muffin",      "Blueberry fresh",  25, "🧁", "Food")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recycler   = findViewById<RecyclerView>(R.id.recyclerMenu)
        val tvCart     = findViewById<TextView>(R.id.tvCartCount)
        val tvTotal    = findViewById<TextView>(R.id.tvCartTotal)
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)

        // 2-column grid
        recycler.layoutManager = GridLayoutManager(this, 2)

        val adapter = MenuAdapter(menuItems) { item ->
            cart.add(item)
            val total = cart.sumOf { it.price }
            tvCart.text = "🛒 ${cart.size}"
            tvTotal.text = "Cart total: R $total"
            tvTotal.visibility = View.VISIBLE
            Toast.makeText(this, "${item.name} added!", Toast.LENGTH_SHORT).show()
        }

        recycler.adapter = adapter

        btnCheckout.setOnClickListener {
            if (cart.isEmpty()) {
                Toast.makeText(this, "Your cart is empty", Toast.LENGTH_SHORT).show()
            } else {
                val intent = android.content.Intent(this, CheckoutActivity::class.java)
                intent.putStringArrayListExtra("names",  ArrayList(cart.map { it.name }))
                intent.putIntegerArrayListExtra("prices", ArrayList(cart.map { it.price }))
                intent.putStringArrayListExtra("emojis", ArrayList(cart.map { it.emoji }))
                startActivity(intent)
            }
        }
    }
}