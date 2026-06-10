package com.campsite.commander

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.appcompat.app.AppCompatActivity

/**
 * SplashActivity - The entry point of the Campsite Commander app.
 *
 * Displays the app logo and title for 3 seconds (3000ms),
 * then automatically transitions to the MainActivity (Main Screen).
 *
 * Reference: Android Splash Screen pattern using Handler delay.
 */
class SplashActivity : AppCompatActivity() {

    // Tag used for logging throughout this activity
    private val TAG = "SplashActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Log that the splash screen has started
        Log.i(TAG, "Splash screen launched. Waiting 3 seconds before navigating to Main Screen.")

        // Use a Handler to delay navigation by 3000 milliseconds (3 seconds)
        Handler(Looper.getMainLooper()).postDelayed({

            // Log the transition
            Log.i(TAG, "3 seconds elapsed. Navigating to MainActivity.")

            // Create an Intent to start the MainActivity
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            // Finish SplashActivity so the user cannot navigate back to it
            finish()

        }, 3000) // 3000ms = 3 seconds
    }
}
