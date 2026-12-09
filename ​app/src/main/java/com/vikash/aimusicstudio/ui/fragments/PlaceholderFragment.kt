package com.vikash.aimusicstudio.ui.fragments

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.vikash.aimusicstudio.R

class PlaceholderFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val ctx = requireContext()
        val tabTitle = arguments?.getString(ARG_TITLE) ?: "Home"

        return LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setBackgroundResource(R.drawable.bg_gradient_studio)
            setPadding(40, 40, 40, 40)
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )

            addView(TextView(ctx).apply {
                text = "VIKASH AI MUSIC STUDIO"
                setTextColor(Color.parseColor("#2DD4BF"))
                textSize = 20f
                gravity = Gravity.CENTER
            })

            addView(TextView(ctx).apply {
                text = "$tabTitle Studio Ready"
                setTextColor(Color.WHITE)
                textSize = 16f
                gravity = Gravity.CENTER
                setPadding(0, 16, 0, 0)
            })
        }
    }

    companion object {
        private const val ARG_TITLE = "arg_title"

        fun newInstance(title: String): PlaceholderFragment {
            return PlaceholderFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_TITLE, title)
                }
            }
        }
    }
}
