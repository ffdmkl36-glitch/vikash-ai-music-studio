package com.vikash.aimusicstudio

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.FrameLayout
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = FrameLayout(this).apply {
            setBackgroundResource(R.drawable.bg_gradient_studio)
        }

        val logo = ImageView(this).apply {
            setImageResource(R.drawable.ic_vikash_logo)
        }

        val params = FrameLayout.LayoutParams(240, 240).apply {
            gravity = android.view.Gravity.CENTER
        }
        root.addView(logo, params)
        setContentView(root)

        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 1200)
    }
}
