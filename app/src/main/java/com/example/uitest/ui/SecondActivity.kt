package com.example.uitest.ui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.commit
import com.example.uitest.R
import com.example.uitest.databinding.ActivitySecondBinding
import com.example.uitest.view.LeftFragment
import com.example.uitest.view.RightFragment

class SecondActivity : AppCompatActivity() {
    private val SecondActivity.isImmersiveMode: Boolean get() = true
    private lateinit var secondBinding: ActivitySecondBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        secondBinding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(secondBinding.root)
        if (savedInstanceState == null){
            loadLeftFragment()
        }
        if (savedInstanceState==null){
            loadRightFragment()
        }
        applyImmersiveState()
    }
    private fun applyImmersiveState() {
        val windowInsetsController = WindowCompat.getInsetsController(window, window.decorView)
        if (isImmersiveMode) {
            windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
        } else {
            windowInsetsController.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_DEFAULT
            windowInsetsController.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            applyImmersiveState()
        }
    }

    private fun loadRightFragment() {
        supportFragmentManager.commit {
            add(R.id.rightScope, RightFragment())
        }
    }

    private fun loadLeftFragment() {
        supportFragmentManager.commit {
            add(R.id.leftScope, LeftFragment())
        }
    }
}