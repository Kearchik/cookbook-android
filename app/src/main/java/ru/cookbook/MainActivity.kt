package ru.cookbook

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.windowsizeclass.*
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import ru.cookbook.data.KitchenRepository
import ru.cookbook.presentation.*

class MainActivity : ComponentActivity() {
    private val model by viewModels<KitchenModel> {
        viewModelFactory {
            initializer {
                val json = assets.open("todos.json").bufferedReader().use { it.readText() }
                KitchenModel(KitchenRepository(json), createSavedStateHandle())
            }
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            CookTheme { KitchenNav(model, width) }
        }
    }

    override fun onStart() { super.onStart(); Log.d(TAG, "onStart") }
    override fun onResume() { super.onResume(); Log.d(TAG, "onResume") }
    override fun onPause() { Log.d(TAG, "onPause"); super.onPause() }
    override fun onStop() { Log.d(TAG, "onStop"); super.onStop() }
    override fun onDestroy() { Log.d(TAG, "onDestroy"); super.onDestroy() }

    companion object { const val TAG = "CookLifecycle" }
}
