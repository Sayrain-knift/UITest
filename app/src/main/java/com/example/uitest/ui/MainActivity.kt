package com.example.uitest.ui

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.fragment.app.commit
import com.example.uitest.R
import com.example.uitest.databinding.ActivityMainBinding
import com.example.uitest.view.UpFragment
import com.example.uitest.view.DownFragment

private val MainActivity.isImmersiveMode: Boolean get() = true

class MainActivity : AppCompatActivity() {
    private lateinit var mainBinding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mainBinding.root)

        if(savedInstanceState == null){
            loadUpFragment()
        }

        if (savedInstanceState == null){
            loadDownFragment()
        }
        applyImmersiveState()
    }

    @SuppressLint("SuspiciousIndentation")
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

    private fun loadUpFragment() {
        //这里commit和add需要添加ktx依赖库才可以使用
        supportFragmentManager.commit {
            add(R.id.upScope, UpFragment())
        }
    }

    private fun loadDownFragment(){
        supportFragmentManager.commit{
            add(R.id.downScope, DownFragment())
        }
    }
}