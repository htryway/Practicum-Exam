package com.campsite.commander

/**
 * GearData.kt - Central data storage for the Campsite Commander app.
 *
 * Uses parallel arrays to store camping gear details.
 * Each index across all arrays represents one gear item.
 *
 * For example, index 0 = Tent / Shelter / 1 / "4-person waterproof"
 *
 * Reference: Parallel arrays pattern for structured data in Kotlin.
 */
object GearData {

    // Array storing the name of each gear item
    val itemNames = arrayListOf(
        "Tent",
        "Marshmallows",
        "Flashlight",
        "First Aid Kit",
        "Sleeping Bag",
        "Water Bottle"
    )

    // Array storing the category for each gear item
    // Categories: Shelter, Food, Safety, First Aid, Cooking
    val itemCategories = arrayListOf(
        "Shelter",
        "Food",
        "Safety",
        "First Aid",
        "Shelter",
        "Food"
    )

    // Array storing the quantity of each gear item
    val itemQuantities = arrayListOf(
        1,
        3,
        2,
        1,
        2,
        4
    )

    // Array storing additional comments/notes for each gear item
    val itemComments = arrayListOf(
        "4-person waterproof",
        "For S'mores (Mega size)",
        "Check batteries (AA)",
        "Check expiry dates",
        "Rated -10°C",
        "1L stainless steel"
    )

    /**
     * Adds a new gear item to all parallel arrays simultaneously.
     *
     * @param name     The name of the gear item
     * @param category The category (e.g., Shelter, Food, Safety)
     * @param quantity The number of units
     * @param comments Additional notes or packing tips
     */
    fun addItem(name: String, category: String, quantity: Int, comments: String) {
        itemNames.add(name)
        itemCategories.add(category)
        itemQuantities.add(quantity)
        itemComments.add(comments)
    }

    /**
     * Calculates the total number of individual items packed.
     * Uses a loop to sum all quantities across the quantities array.
     *
     * @return Int - the total quantity of all items combined
     */
    fun calculateTotalItems(): Int {
        var total = 0
        // Loop through every quantity in the array and add it to the total
        for (quantity in itemQuantities) {
            total += quantity
        }
        return total
    }

    /**
     * Returns the total number of unique gear entries (rows).
     *
     * @return Int - the size of the itemNames array
     */
    fun getItemCount(): Int {
        return itemNames.size
    }
}
