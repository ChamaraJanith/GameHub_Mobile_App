package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class HomePageActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)
        supportActionBar?.hide()

        val browseGamesAction = findViewById<LinearLayout>(R.id.browse_games_action)
        browseGamesAction?.setOnClickListener {
            val intent = Intent(this, BrowserActivity::class.java)
            startActivity(intent)
        }

        val myLibraryAction = findViewById<LinearLayout>(R.id.my_library_action)
        myLibraryAction?.setOnClickListener {
            val intent = Intent(this, LibraryActivity::class.java)
            startActivity(intent)
        }

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        try {
            val navHome = findViewById<LinearLayout>(R.id.nav_home)
            val navGames = findViewById<LinearLayout>(R.id.nav_games)
            val navLibrary = findViewById<LinearLayout>(R.id.nav_library)
            val navProfile = findViewById<LinearLayout>(R.id.nav_profile)

            navHome?.setOnClickListener {
            }

            navGames?.setOnClickListener {
                val intent = Intent(this, BrowserActivity::class.java)
                startActivity(intent)
                finish()
            }
            navLibrary?.setOnClickListener {
                val intent = Intent(this, LibraryActivity::class.java)
                startActivity(intent)
                finish()
            }

            navProfile?.setOnClickListener {
                try {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    finish()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
