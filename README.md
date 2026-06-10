# 🌲 Campsite Commander

**An Android app built with Kotlin in Android Studio**  
*Inventory management for outdoor adventures*

---

##  App Overview

Campsite Commander is a camping gear packing list app that allows users to:
- Add, view, and organise camping gear items
- Categorise items (Shelter, Food, Safety, First Aid, Cooking)
- Track quantities and notes for each item
- View the total number of items packed (calculated with a loop)

---

##  App Structure

The app consists of **4 screens**:

| Screen | Activity | Description |
|--------|----------|-------------|
| Splash Screen | `SplashActivity` | Displays logo and title for 3 seconds, then auto-navigates to Main Screen |
| Main Screen | `MainActivity` | Shows Total Items Packed, Add Gear button, View Gear button |
| Add Gear Screen | `AddGearActivity` | Form to add new gear with input validation |
| Detailed View Screen | `DetailedViewActivity` | Full gear list with Back to Base navigation |

---

##  Technical Implementation

### Parallel Arrays (Data Storage)
All gear data is stored in `GearData.kt` using **parallel arrays**:
- `itemNames[]` – Name of each gear item
- `itemCategories[]` – Category (e.g., Shelter, Food)
- `itemQuantities[]` – Quantity of each item
- `itemComments[]` – Notes/packing tips

Each index across all arrays represents one complete gear entry.

### Loops
A `for` loop in `GearData.calculateTotalItems()` iterates over the quantities array to calculate the total number of items packed. This total is displayed on both the Main Screen and Detailed View Screen.

```kotlin
fun calculateTotalItems(): Int {
    var total = 0
    for (quantity in itemQuantities) {
        total += quantity
    }
    return total
}
```

### Screen Navigation
- `SplashActivity` → `MainActivity` via `Intent` after 3000ms delay
- `MainActivity` → `AddGearActivity` via `Intent` on button click
- `MainActivity` → `DetailedViewActivity` via `Intent` on button click
- `AddGearActivity` → `MainActivity` via `finish()` after save/cancel
- `DetailedViewActivity` → `MainActivity` via `finish()` on Back to Base

### Input Validation
`AddGearActivity` validates all fields before saving:
- Item name must not be empty and at least 2 characters
- Quantity must be a valid integer greater than 0
- Constructive Toast messages guide the user on errors

### Logging
`Log.i()` and `Log.d()` are used throughout all activities to log:
- Activity lifecycle events (onCreate, onResume)
- Navigation events
- Data operations (item added, total calculated)
- Validation failures

---

##  Design

- **Theme:** Dark Mode with nature-inspired colour palette
- **Background:** Deep forest green (`#1A2E1A`)
- **Accent:** Warm gold (`#FFC107`) for titles and primary buttons
- **Highlights:** Bright green (`#4CAF50`) for stats and totals
- **Text:** Off-white (`#E8F5E9`) for readability on dark backgrounds

---

##  File Structure

```
app/src/main/
├── kotlin/com/campsite/commander/
│   ├── SplashActivity.kt        # Splash screen (3s delay → Main)
│   ├── MainActivity.kt          # Main screen (totals + navigation)
│   ├── AddGearActivity.kt       # Add gear form + validation
│   ├── DetailedViewActivity.kt  # Full gear list + Back to Base
│   └── GearData.kt              # Parallel arrays + loop functions
├── res/
│   ├── layout/
│   │   ├── activity_splash.xml
│   │   ├── activity_main.xml
│   │   ├── activity_add_gear.xml
│   │   └── activity_detailed_view.xml
│   ├── values/
│   │   ├── colors.xml           # Nature colour palette
│   │   ├── strings.xml          # String resources
│   │   └── themes.xml           # Dark theme
│   └── drawable/
│       └── gear_card_background.xml  # Rounded card background
└── AndroidManifest.xml
```

---

##  Sample Data (Pre-loaded)

| Item Name | Category | Quantity | Comments |
|-----------|----------|----------|----------|
| Tent | Shelter | 1 | 4-person waterproof |
| Marshmallows | Food | 3 | For S'mores (Mega size) |
| Flashlight | Safety | 2 | Check batteries (AA) |
| First Aid Kit | First Aid | 1 | Check expiry dates |
| Sleeping Bag | Shelter | 2 | Rated -10°C |
| Water Bottle | Food | 4 | 1L stainless steel |

**Total Items Packed (loop result): 13**

---

##  How to Run

1. Clone this repository using the campus GitHub repo link
2. Open the project in **Android Studio**
3. Connect a device or start an emulator
4. Click **Run** (▶️) or press `Shift+F10`
5. The app will launch with the Splash Screen

> Minimum SDK: API 24 (Android 7.0)  
> Target SDK: API 34 (Android 14)  
> Language: Kotlin

---

##  Assessment Checklist

- [x] Kotlin source code with comments
- [x] Parallel arrays for data storage
- [x] Loop to calculate total items
- [x] Splash screen (3 second delay)
- [x] Main screen with Total Items display
- [x] Add Gear screen with input validation
- [x] Detailed View screen with full gear list
- [x] Screen navigation between all screens
- [x] Back to Base navigation button
- [x] Dark Mode / nature-themed UI
- [x] Logging throughout (`Log.i`, `Log.d`, `Log.w`)
- [x] README on GitHub
- [x] Pseudocode document

---

*© The Independent Institute of Education (Pty) Ltd 2026*
