package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondOnboard : AppCompatActivity() {

    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard2)
        supportActionBar?.hide()

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        nextButton = findViewById(R.id.next_button)

    }

    private fun setupClickListeners() {
        nextButton.setOnClickListener {
            navigateToThirdOnboard()
        }
    }


    private fun navigateToThirdOnboard() {
        val intent = Intent(this, ThirdOnboard::class.java)
        startActivity(intent)
        finish()
    }
}