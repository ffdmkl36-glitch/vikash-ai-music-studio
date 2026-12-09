package com.vikash.aimusicstudio

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            setBackgroundColor(Color.parseColor("#141B2D"))
        }

        try {
            val containerId = ViewGroup.generateViewId()
            val container = FrameLayout(this).apply {
                id = containerId
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT
                ).apply {
                    bottomMargin = 180
                }
            }
            root.addView(container)

            val bottomNav = BottomNavigationView(this).apply {
                layoutParams = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    gravity = Gravity.BOTTOM
                }
                inflateMenu(R.menu.bottom_nav_menu)
                setOnItemSelectedListener { item ->
                    val title = item.title?.toString() ?: "Home"
                    supportFragmentManager.beginTransaction()
                        .replace(containerId, PlaceholderFragment.newInstance(title))
                        .commit()
                    true
                }
            }
            root.addView(bottomNav)

            if (savedInstanceState == null) {
                supportFragmentManager.beginTransaction()
                    .replace(containerId, PlaceholderFragment.newInstance("Home"))
                    .commit()
            }

            setContentView(root)
        } catch (e: Throwable) {
            showErrorOnScreen(e)
        }
    }

    private fun showErrorOnScreen(error: Throwable) {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(Color.parseColor("#141B2D"))
            setPadding(32, 48, 32, 48)
        }
        val tv = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 14f
            text = "App Crash Detail:\n\n${error.javaClass.name}: ${error.message}\n\n${error.stackTraceToString().take(1200)}"
        }
        scroll.addView(tv)
        setContentView(scroll)
    }
}
