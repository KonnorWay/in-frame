package com.example.todolist

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.windowsizeclass.*
import com.example.todolist.navigation.FrameNav
import com.example.todolist.ui.theme.FrameTheme

class MainActivity : ComponentActivity() {
    private fun event(name: String) {
        Log.d("FrameLife", name)
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        event("onCreate")
        enableEdgeToEdge()
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            FrameTheme { FrameNav(width) }
        }
    }

    override fun onStart() { super.onStart(); event("onStart") }
    override fun onResume() { super.onResume(); event("onResume") }
    override fun onPause() { event("onPause"); super.onPause() }
    override fun onStop() { event("onStop"); super.onStop() }
    override fun onDestroy() { event("onDestroy"); super.onDestroy() }
}
