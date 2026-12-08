package com.vikash.aimusicstudio

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.commit
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.vikash.aimusicstudio.ui.fragments.PlaceholderFragment

class MainActivity : AppCompatActivity() {

    private val containerId: Int by lazy { View.generateViewId() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundResource(R.drawable.bg_gradient_studio)
        }

        val header = TextView(this).apply {
            text = "VIKASH AI MUSIC STUDIO"
            textSize = 18f
            setTextColor(Color.parseColor("#00E5FF"))
            setPadding(40, 36, 40, 24)
        }

        val fragmentContainer = FrameLayout(this).apply {
            id = containerId
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        }

        val bottomNav = BottomNavigationView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            setBackgroundColor(Color.parseColor("#111522"))
            inflateMenu(R.menu.bottom_nav_menu)
            setOnItemSelectedListener { item ->
                when (item.itemId) {
                    R.id.nav_home -> {
                        openFragment(PlaceholderFragment.newInstance("Home Studio"))
                        true
                    }
                    R.id.nav_create -> {
                        openFragment(PlaceholderFragment.newInstance("Create Song"))
                        true
                    }
                    R.id.nav_library -> {
                        openFragment(PlaceholderFragment.newInstance("My Tracks"))
                        true
                    }
                    else -> false
                }
            }
        }

        layout.addView(header)
        layout.addView(fragmentContainer)
        layout.addView(bottomNav)
        setContentView(layout)

        if (savedInstanceState == null) {
            openFragment(PlaceholderFragment.newInstance("Home Studio"))
        }
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.commit {
            replace(containerId, fragment)
        }
    }
}
