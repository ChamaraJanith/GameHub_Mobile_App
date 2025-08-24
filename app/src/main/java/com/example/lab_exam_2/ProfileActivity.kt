package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class ProfileActivity : AppCompatActivity() {

    private var isNavigating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_profile)
            supportActionBar?.hide()

            setupClickListeners()
            setupBottomNavigation()
        } catch (e: Exception) {
            e.printStackTrace()
            navigateToHome()
        }
    }

    private fun setupClickListeners() {
        try {

            findViewById<ImageView>(R.id.back_button)?.setOnClickListener {
                if (!isNavigating) {
                    navigateToHome()
                }
            }


            findViewById<ImageView>(R.id.settings_icon)?.setOnClickListener {
                startActivity(Intent(this, SettingsActivity::class.java))
            }
            findViewById<LinearLayout>(R.id.logout_option)?.setOnClickListener {
                if (!isNavigating) {
                    navigateToMain()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupBottomNavigation() {
        try {
            val navHome = findViewById<ConstraintLayout>(R.id.nav_home)
            val navGames = findViewById<ConstraintLayout>(R.id.nav_games)
            val navLibrary = findViewById<ConstraintLayout>(R.id.nav_library)
            val navProfile = findViewById<ConstraintLayout>(R.id.nav_profile)

            navHome?.setOnClickListener {
                if (!isNavigating) {
                    safeNavigate {
                        val intent = Intent(this, HomePageActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
            }

            navGames?.setOnClickListener {
                if (!isNavigating) {
                    safeNavigate {
                        val intent = Intent(this, BrowserActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
            }

            navLibrary?.setOnClickListener {
                if (!isNavigating) {
                    safeNavigate {
                        val intent = Intent(this, LibraryActivity::class.java)
                        startActivity(intent)
                        finish()
                    }
                }
            }

            navProfile?.setOnClickListener {
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun safeNavigate(navigationAction: () -> Unit) {
        if (isNavigating) return

        isNavigating = true
        try {
            navigationAction()
        } catch (e: Exception) {
            e.printStackTrace()
            isNavigating = false
        }
    }

    private fun navigateToHome() {
        if (isNavigating) return

        isNavigating = true
        try {
            val intent = Intent(this, HomePageActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        } catch (e: Exception) {
            e.printStackTrace()
            finish()
        }
    }

    private fun navigateToMain() {
        if (isNavigating) return

        isNavigating = true
        try {
            val builder = androidx.appcompat.app.AlertDialog.Builder(this)
            builder.setTitle("Logout")
            builder.setMessage("Are you sure you want to logout?")

            builder.setPositiveButton("Logout") { _, _ ->
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)
                finish()
            }

            builder.setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
                isNavigating = false
            }

            builder.show()
        } catch (e: Exception) {
            e.printStackTrace()
            isNavigating = false
        }
    }

    override fun onBackPressed() {
        navigateToHome()
    }

    override fun onDestroy() {
        super.onDestroy()
        isNavigating = false
    }
}
