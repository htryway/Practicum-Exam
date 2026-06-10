package com.campsite.commander

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * MainActivity - The Main Screen of Campsite Commander.
 *
 * Displays:
 *  - Total Items Packed (calculated using a loop in GearData)
 *  - A button to navigate to AddGearActivity (Add Gear)
 *  - A button to navigate to DetailedViewActivity (View Gear List)
 *
 * Uses a dark/nature-themed colour palette defined in themes.xml.
 *
 * Reference: Android Activity lifecycle, Intent navigation.
 */
class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"

    // UI components
    private lateinit var tvTotalItems: TextView
    private lateinit var btnAddGear: Button
    private lateinit var btnViewGear: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.i(TAG, "MainActivity created. Loading main screen.")

        // Link UI components to their XML views by ID
        tvTotalItems = findViewById(R.id.tvTotalItems)
        btnAddGear = findViewById(R.id.btnAddGear)
        btnViewGear = findViewById(R.id.btnViewGear)

        // Set click listener for Add Gear button
        btnAddGear.setOnClickListener {
            Log.d(TAG, "Add Gear button clicked. Navigating to AddGearActivity.")
            val intent = Intent(this, AddGearActivity::class.java)
            startActivity(intent)
        }

        // Set click listener for View Gear button
        btnViewGear.setOnClickListener {
            Log.d(TAG, "View Gear button clicked. Navigating to DetailedViewActivity.")
            val intent = Intent(this, DetailedViewActivity::class.java)
            startActivity(intent)
        }
    }

    /**
     * onResume is called every time this activity becomes visible.
     * We refresh the total items count here so it stays up-to-date
     * after the user adds new gear and returns to this screen.
     */
    override fun onResume() {
        super.onResume()
        updateTotalItemsDisplay()
    }

    /**
     * Calls GearData.calculateTotalItems() which uses a loop,
     * then updates the TextView on screen.
     */
    private fun updateTotalItemsDisplay() {
        val total = GearData.calculateTotalItems()
        Log.i(TAG, "Total items packed (calculated by loop): $total")
        tvTotalItems.text = "Total Items Packed: $total"
    }
}
