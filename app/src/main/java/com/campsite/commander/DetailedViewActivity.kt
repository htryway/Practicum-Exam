package com.campsite.commander

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

/**
 * DetailedViewActivity - The Detailed View Screen of Campsite Commander.
 *
 * Displays the full packing list with all gear details:
 *  - Item Name
 *  - Category
 *  - Quantity
 *  - Comments / Notes
 *
 * Also shows the total item count (calculated using a loop).
 * Includes a "Back to Base" button to navigate back to the Main Screen.
 *
 * Gear entries are dynamically generated from the GearData parallel arrays.
 *
 * Reference: Dynamic View creation in Kotlin, LinearLayout programmatic usage.
 */
class DetailedViewActivity : AppCompatActivity() {

    private val TAG = "DetailedViewActivity"

    private lateinit var btnBackToBase: Button
    private lateinit var llGearContainer: LinearLayout
    private lateinit var tvDetailedTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed_view)

        Log.i(TAG, "DetailedViewActivity created. Loading gear list.")

        // Link UI components
        btnBackToBase = findViewById(R.id.btnBackToBase)
        llGearContainer = findViewById(R.id.llGearContainer)
        tvDetailedTotal = findViewById(R.id.tvDetailedTotal)

        // Back to Base button returns the user to the Main Screen
        btnBackToBase.setOnClickListener {
            Log.d(TAG, "Back to Base button clicked. Finishing DetailedViewActivity.")
            finish() // Returns to MainActivity (back stack)
        }

        // Load and display all gear items from GearData
        displayGearList()
    }

    /**
     * Loops through the GearData parallel arrays and creates a
     * TextView card for each item, added dynamically to the ScrollView container.
     *
     * Also displays the total item count using GearData.calculateTotalItems().
     */
    private fun displayGearList() {
        val itemCount = GearData.getItemCount()
        Log.i(TAG, "Displaying $itemCount gear items.")

        // Clear any previously added views (in case of refresh)
        llGearContainer.removeAllViews()

        // Loop through all items using index to access parallel arrays
        for (i in 0 until itemCount) {
            val name     = GearData.itemNames[i]
            val category = GearData.itemCategories[i]
            val quantity = GearData.itemQuantities[i]
            val comments = GearData.itemComments[i]

            Log.d(TAG, "Rendering item $i: $name | $category | $quantity | $comments")

            // Build a formatted string for each gear card
            val itemText = """
                🏕️ $name
                📦 Category:  $category
                🔢 Quantity:  $quantity
                📝 Notes:     $comments
            """.trimIndent()

            // Create a TextView to display this item
            val itemView = TextView(this)
            itemView.text = itemText
            itemView.textSize = 14f
            itemView.setPadding(24, 24, 24, 24)
            itemView.setTextColor(ContextCompat.getColor(this, R.color.textPrimary))
            itemView.setBackgroundResource(R.drawable.gear_card_background)

            // Add margin between cards using LayoutParams
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 20)
            itemView.layoutParams = params

            // Add the card to the container
            llGearContainer.addView(itemView)
        }

        // Display total items at the top using the loop-based calculation
        val total = GearData.calculateTotalItems()
        Log.i(TAG, "Total items packed (loop result): $total")
        tvDetailedTotal.text = "Total Items Packed: $total  |  Unique Gear: $itemCount"
    }
}
