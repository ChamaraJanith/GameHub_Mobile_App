package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FirstOnboard : AppCompatActivity() {

    private lateinit var nextButton: Button
    private lateinit var skipButton: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard1)
        supportActionBar?.hide()

        initViews()
        setListeners()
    }

    private fun initViews() {
        nextButton = findViewById(R.id.next_button)
        skipButton = findViewById(R.id.skip_button)
    }

    private fun setListeners() {
        nextButton.setOnClickListener {
            startActivity(Intent(this, SecondOnboard::class.java))
        }


        skipButton.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finishAffinity()
        }
    }
}
