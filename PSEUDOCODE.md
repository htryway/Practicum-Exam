# Campsite Commander – Pseudocode

---

## DATA STORAGE (GearData.kt)

```
DECLARE parallel arrays:
    itemNames      = ["Tent", "Marshmallows", "Flashlight", "First Aid Kit", "Sleeping Bag", "Water Bottle"]
    itemCategories = ["Shelter", "Food", "Safety", "First Aid", "Shelter", "Food"]
    itemQuantities = [1, 3, 2, 1, 2, 4]
    itemComments   = ["4-person waterproof", "For S'mores (Mega size)", "Check batteries (AA)", 
                      "Check expiry dates", "Rated -10°C", "1L stainless steel"]

FUNCTION addItem(name, category, quantity, comments):
    APPEND name     TO itemNames
    APPEND category TO itemCategories
    APPEND quantity TO itemQuantities
    APPEND comments TO itemComments

FUNCTION calculateTotalItems():
    SET total = 0
    FOR EACH quantity IN itemQuantities:
        total = total + quantity
    END FOR
    RETURN total

FUNCTION getItemCount():
    RETURN LENGTH of itemNames
```

---

## SPLASH SCREEN (SplashActivity.kt)

```
ON CREATE:
    DISPLAY splash layout (logo + title + tagline)
    LOG "Splash screen launched"
    
    WAIT 3000 milliseconds
    
    LOG "Navigating to Main Screen"
    START MainActivity
    FINISH SplashActivity  // prevent back navigation to splash
```

---

## MAIN SCREEN (MainActivity.kt)

```
ON CREATE:
    DISPLAY main layout
    LINK tvTotalItems, btnAddGear, btnViewGear to XML views
    
    SET btnAddGear onClick:
        LOG "Add Gear clicked"
        START AddGearActivity

    SET btnViewGear onClick:
        LOG "View Gear clicked"
        START DetailedViewActivity

ON RESUME (called every time screen becomes visible):
    CALL updateTotalItemsDisplay()

FUNCTION updateTotalItemsDisplay():
    SET total = GearData.calculateTotalItems()   // uses a loop
    LOG "Total items: " + total
    SET tvTotalItems text = "Total Items Packed: " + total
```

---

## ADD GEAR SCREEN (AddGearActivity.kt)

```
ON CREATE:
    DISPLAY add gear layout
    LINK etItemName, spinnerCategory, etQuantity, etComments, btnSaveGear, btnCancel
    
    SET UP spinnerCategory with ["Shelter", "Food", "Safety", "First Aid", "Cooking"]
    
    SET btnSaveGear onClick:
        CALL saveGearItem()
    
    SET btnCancel onClick:
        FINISH activity (return to Main Screen)

FUNCTION saveGearItem():
    READ name     FROM etItemName (trim whitespace)
    READ category FROM spinnerCategory
    READ quantityText FROM etQuantity (trim whitespace)
    READ comments FROM etComments (trim whitespace)

    // --- Validation ---
    IF name IS EMPTY THEN:
        SHOW Toast "Please enter an item name."
        FOCUS etItemName
        RETURN

    IF LENGTH of name < 2 THEN:
        SHOW Toast "Item name must be at least 2 characters."
        FOCUS etItemName
        RETURN

    IF quantityText IS EMPTY THEN:
        SHOW Toast "Please enter a quantity."
        FOCUS etQuantity
        RETURN

    SET quantity = CONVERT quantityText TO INTEGER
    IF quantity IS NOT A VALID NUMBER THEN:
        SHOW Toast "Quantity must be a whole number (e.g., 2)."
        FOCUS etQuantity
        RETURN

    IF quantity <= 0 THEN:
        SHOW Toast "Quantity must be at least 1."
        FOCUS etQuantity
        RETURN

    // --- Save ---
    LOG "Saving item: " + name + category + quantity + comments
    CALL GearData.addItem(name, category, quantity, comments)
    SHOW Toast name + " added to your pack!"
    FINISH activity (return to Main Screen)
```

---

## DETAILED VIEW SCREEN (DetailedViewActivity.kt)

```
ON CREATE:
    DISPLAY detailed view layout
    LINK btnBackToBase, llGearContainer, tvDetailedTotal
    
    SET btnBackToBase onClick:
        LOG "Back to Base clicked"
        FINISH activity (return to Main Screen)
    
    CALL displayGearList()

FUNCTION displayGearList():
    SET itemCount = GearData.getItemCount()
    LOG "Displaying " + itemCount + " gear items"
    
    CLEAR all views from llGearContainer
    
    FOR i FROM 0 TO itemCount - 1:
        READ name     = GearData.itemNames[i]
        READ category = GearData.itemCategories[i]
        READ quantity = GearData.itemQuantities[i]
        READ comments = GearData.itemComments[i]
        
        LOG "Rendering item " + i + ": " + name
        
        CREATE TextView with formatted text:
            "🏕️ [name]"
            "📦 Category: [category]"
            "🔢 Quantity: [quantity]"
            "📝 Notes: [comments]"
        
        STYLE TextView (padding, colours, card background, margins)
        ADD TextView TO llGearContainer
    END FOR
    
    SET total = GearData.calculateTotalItems()   // uses a loop
    LOG "Total items (loop result): " + total
    SET tvDetailedTotal text = "Total Items Packed: " + total + "  |  Unique Gear: " + itemCount
```

---

## NAVIGATION FLOW

```
App Launch
    └─► SplashActivity  (3 seconds)
            └─► MainActivity (Main Screen)
                    ├─► [Add Gear button]  ──► AddGearActivity
                    │                               └─► [Save / Cancel] ──► back to MainActivity
                    └─► [View Gear button] ──► DetailedViewActivity
                                                    └─► [Back to Base]  ──► back to MainActivity
```
