package com.example.lab_exam_2

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter

class LibraryActivity : AppCompatActivity() {

    private var isNavigating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_library)
            supportActionBar?.hide()

            setupClickListeners()
            addDataToPieChart()
            setupTabListeners()
            setupBottomNavigation()
        } catch (e: Exception) {
            e.printStackTrace()
            navigateToHomePage()
        }
    }

    private fun setupClickListeners() {
        try {

            findViewById<ImageView>(R.id.back_button)?.setOnClickListener {
                if (!isNavigating) {
                    navigateToHomePage()
                }
            }

            findViewById<ImageView>(R.id.search_icon)?.setOnClickListener {
                toggleSearchBar()
            }


            findViewById<ImageView>(R.id.filter_icon)?.setOnClickListener {

            }


            findViewById<TextView>(R.id.sort_by)?.setOnClickListener {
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
                safeNavigate {
                    val intent = Intent(this, HomePageActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }

            navGames?.setOnClickListener {
                safeNavigate {
                    val intent = Intent(this, BrowserActivity::class.java)
                    startActivity(intent)
                    finish()
                }
            }

            navLibrary?.setOnClickListener {
            }

            navProfile?.setOnClickListener {
                safeNavigate {
                    val intent = Intent(this, ProfileActivity::class.java)
                    startActivity(intent)
                    finish()
                }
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

    private fun setupTabListeners() {
        try {
            val tabAll = findViewById<TextView>(R.id.tab_all)
            val tabRecent = findViewById<TextView>(R.id.tab_recent)
            val tabFavorites = findViewById<TextView>(R.id.tab_favorites)

            tabAll?.setOnClickListener {
                selectTab(tabAll, tabRecent, tabFavorites)
            }

            tabRecent?.setOnClickListener {
                selectTab(tabRecent, tabAll, tabFavorites)
            }

            tabFavorites?.setOnClickListener {
                selectTab(tabFavorites, tabAll, tabRecent)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun selectTab(selectedTab: TextView?, vararg otherTabs: TextView?) {
        try {
            selectedTab?.apply {
                setBackgroundResource(R.drawable.tab_selected_bg)
                setTextColor(Color.parseColor("#000000"))
            }

            otherTabs.forEach { tab ->
                tab?.apply {
                    setBackgroundResource(R.drawable.tab_unselected_bg)
                    setTextColor(Color.parseColor("#888888"))
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun toggleSearchBar() {
        try {
            val searchFrame = findViewById<View>(R.id.search_frame)
            searchFrame?.let {
                it.visibility = if (it.visibility == View.GONE) View.VISIBLE else View.GONE
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun navigateToHomePage() {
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

    private fun addDataToPieChart() {
        try {
            val pieChart = findViewById<PieChart>(R.id.pie_chart) ?: return

            val entries = arrayListOf(
                PieEntry(50f, "Completed"),
                PieEntry(30f, "In Progress"),
                PieEntry(20f, "Not Started")
            )

            val dataSet = PieDataSet(entries, "Game Progress")
            dataSet.colors = listOf(
                Color.parseColor("#00FF41"), // Green
                Color.parseColor("#FF9500"), // Orange
                Color.parseColor("#888888")  // Gray
            )

            dataSet.valueTextSize = 14f
            dataSet.valueTextColor = Color.WHITE
            dataSet.valueFormatter = PercentFormatter()
            dataSet.sliceSpace = 3f
            dataSet.selectionShift = 8f

            val pieData = PieData(dataSet)
            pieChart.data = pieData

            pieChart.apply {
                description.isEnabled = false
                legend.isEnabled = false
                setUsePercentValues(true)
                setEntryLabelColor(Color.WHITE)
                setEntryLabelTextSize(12f)
                holeRadius = 45f
                transparentCircleRadius = 50f
                setHoleColor(Color.parseColor("#252525"))
                setTransparentCircleColor(Color.parseColor("#252525"))
                setTransparentCircleAlpha(50)
                isRotationEnabled = false
                isHighlightPerTapEnabled = false
                animateY(1000)
            }

            pieChart.invalidate()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onBackPressed() {
        navigateToHomePage()
    }

    override fun onDestroy() {
        super.onDestroy()
        isNavigating = false
    }
}
