package com.example.lab_exam_2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BrowserActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_browser)
        supportActionBar?.hide()

        val backButton = findViewById<ImageView>(R.id.back_button)
        backButton.setOnClickListener {
            navigateToHome()
        }

        val categoriesRecycler = findViewById<RecyclerView>(R.id.categories_recycler)
        categoriesRecycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val featuredGamesRecycler = findViewById<RecyclerView>(R.id.featured_games_recycler)
        featuredGamesRecycler.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        val trendingGamesRecycler = findViewById<RecyclerView>(R.id.trending_games_recycler)
        trendingGamesRecycler.layoutManager = GridLayoutManager(this, 2)

        val newReleasesRecycler = findViewById<RecyclerView>(R.id.new_releases_recycler)
        newReleasesRecycler.layoutManager = GridLayoutManager(this, 2)

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        val navHome = findViewById<LinearLayout>(R.id.nav_home)
        val navGames = findViewById<LinearLayout>(R.id.nav_games)
        val navLibrary = findViewById<LinearLayout>(R.id.nav_library)
        val navProfile = findViewById<LinearLayout>(R.id.nav_profile)

        navHome.setOnClickListener {
            navigateToHome()
        }

        navGames.setOnClickListener {

        }

        navLibrary.setOnClickListener {
            val intent = Intent(this, LibraryActivity::class.java)
            startActivity(intent)
            finish()
        }

        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomePageActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        navigateToHome()
    }
}
