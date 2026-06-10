package com.campsite.commander

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * AddGearActivity - Screen for adding a new camping gear item.
 *
 * Collects:
 *  - Item Name (EditText)
 *  - Category (Spinner dropdown: Shelter, Food, Safety, First Aid, Cooking)
 *  - Quantity (EditText - numeric)
 *  - Comments/Notes (EditText)
 *
 * Performs input validation and provides constructive error feedback.
 * On success, adds the item to GearData parallel arrays and returns to Main Screen.
 *
 * Reference: Android input validation, Spinner adapter, Toast messages.
 */
class AddGearActivity : AppCompatActivity() {

    private val TAG = "AddGearActivity"

    // UI components
    private lateinit var etItemName: EditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var etQuantity: EditText
    private lateinit var etComments: EditText
    private lateinit var btnSaveGear: Button
    private lateinit var btnCancel: Button

    // Available categories for the Spinner
    private val categories = arrayOf("Shelter", "Food", "Safety", "First Aid", "Cooking")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_gear)

        Log.i(TAG, "AddGearActivity created.")

        // Link UI components
        etItemName = findViewById(R.id.etItemName)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        etQuantity = findViewById(R.id.etQuantity)
        etComments = findViewById(R.id.etComments)
        btnSaveGear = findViewById(R.id.btnSaveGear)
        btnCancel = findViewById(R.id.btnCancel)

        // Set up the Spinner with the categories array using an ArrayAdapter
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = adapter

        // Save button: validate inputs, then save to GearData
        btnSaveGear.setOnClickListener {
            Log.d(TAG, "Save Gear button clicked.")
            saveGearItem()
        }

        // Cancel button: go back without saving
        btnCancel.setOnClickListener {
            Log.d(TAG, "Cancel button clicked. Returning to MainActivity.")
            finish()
        }
    }

    /**
     * Validates all input fields.
     * If valid, adds the new item to GearData and finishes the activity.
     * If invalid, shows a Toast with specific constructive feedback.
     */
    private fun saveGearItem() {
        // Read input values from UI fields
        val name = etItemName.text.toString().trim()
        val category = spinnerCategory.selectedItem.toString()
        val quantityText = etQuantity.text.toString().trim()
        val comments = etComments.text.toString().trim()

        // --- Input Validation ---

        // Check: item name must not be empty
        if (name.isEmpty()) {
            Log.w(TAG, "Validation failed: Item name is empty.")
            Toast.makeText(this, "Please enter an item name.", Toast.LENGTH_SHORT).show()
            etItemName.requestFocus()
            return
        }

        // Check: item name should be at least 2 characters
        if (name.length < 2) {
            Log.w(TAG, "Validation failed: Item name too short.")
            Toast.makeText(this, "Item name must be at least 2 characters.", Toast.LENGTH_SHORT).show()
            etItemName.requestFocus()
            return
        }

        // Check: quantity must not be empty
        if (quantityText.isEmpty()) {
            Log.w(TAG, "Validation failed: Quantity is empty.")
            Toast.makeText(this, "Please enter a quantity.", Toast.LENGTH_SHORT).show()
            etQuantity.requestFocus()
            return
        }

        // Check: quantity must be a valid integer
        val quantity = quantityText.toIntOrNull()
        if (quantity == null) {
            Log.w(TAG, "Validation failed: Quantity is not a valid number.")
            Toast.makeText(this, "Quantity must be a whole number (e.g., 2).", Toast.LENGTH_SHORT).show()
            etQuantity.requestFocus()
            return
        }

        // Check: quantity must be greater than zero
        if (quantity <= 0) {
            Log.w(TAG, "Validation failed: Quantity is zero or negative.")
            Toast.makeText(this, "Quantity must be at least 1.", Toast.LENGTH_SHORT).show()
            etQuantity.requestFocus()
            return
        }

        // --- All validation passed. Save item to GearData. ---
        Log.i(TAG, "Validation passed. Adding item: $name | $category | $quantity | $comments")

        GearData.addItem(name, category, quantity, comments)

        // Confirm success to the user
        Toast.makeText(this, "$name added to your pack!", Toast.LENGTH_SHORT).show()

        // Return to the Main Screen
        finish()
    }
}
