package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)
        supportActionBar?.hide()

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Back button - SIMPLE NAVIGATION TO PROFILE
        findViewById<ImageView>(R.id.back_button)?.setOnClickListener {
            navigateToProfile()
        }
    }

    private fun navigateToProfile() {
        startActivity(Intent(this, ProfileActivity::class.java))
        finish()
    }

    override fun onBackPressed() {
        navigateToProfile()
    }
}
