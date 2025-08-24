package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
        supportActionBar?.hide()


        findViewById<Button>(R.id.btnRegister).setOnClickListener {
            startActivity(Intent(this, HomePageActivity::class.java))
            finishAffinity()
        }


        findViewById<Button>(R.id.btnLoginHere).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}
