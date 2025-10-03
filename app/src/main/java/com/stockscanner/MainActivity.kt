package com.stockscanner

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import com.google.android.material.color.DynamicColors
import com.stockscanner.databinding.ActivityMainBinding
import com.stockscanner.preferences.ThemePreferenceStorage
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

/**
 * Main Activity - Entry point for the Stock Scanner application.
 * 
 * Handles:
 * - Navigation Component setup and management
 * - Material Design 3 theming and dynamic colors
 * - Fragment lifecycle management
 * - System UI and edge-to-edge display
 * - Action bar configuration
 * 
 * Constitutional Requirements:
 * - Clean mobile interface with Material Design 3
 * - Proper navigation between Configuration and Main screens
 * - Responsive design across screen sizes
 * - Simple activity architecture without over-engineering
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    @Inject lateinit var themePrefs: ThemePreferenceStorage
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Apply Material You dynamic colors only if user preference enabled
        if (themePrefs.isDynamicColorEnabled()) {
            DynamicColors.applyToActivityIfAvailable(this)
        }
        
        // Enable edge-to-edge display
        enableEdgeToEdge()
        
        // Initialize view binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Setup navigation
        setupNavigation()
        
        // Setup system UI
        setupSystemUI()
        
        // Setup action bar
        setupActionBar()
    }
    
    /**
     * Sets up Navigation Component
     */
    private fun setupNavigation() {
        // Get NavHostFragment and NavController
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_content_main) as NavHostFragment
        navController = navHostFragment.navController
        
        // Configure top-level destinations
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.mainFragment,
                R.id.configurationFragment
            )
        )
        
        // Setup action bar with navigation
        setupActionBarWithNavController(navController, appBarConfiguration)
    }
    
    /**
     * Sets up system UI for edge-to-edge display
     */
    private fun setupSystemUI() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    
    /**
     * Sets up action bar configuration
     */
    private fun setupActionBar() {
        setSupportActionBar(binding.toolbar)
        
        // Configure action bar appearance
        supportActionBar?.apply {
            setDisplayShowTitleEnabled(true)
            setDisplayHomeAsUpEnabled(false)
            title = getString(R.string.app_name)
        }
    }
    
    /**
     * Handles navigation up button clicks
     */
    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
    
    /**
     * Handles back button navigation
     */
    override fun onBackPressed() {
        // Check if we can navigate up
        if (!navController.navigateUp()) {
            // If we're at the top level, handle back normally
            super.onBackPressed()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        // Initialize checked state based on preference
        val item = menu.findItem(R.id.action_toggle_dynamic_color)
        item.isChecked = themePrefs.isDynamicColorEnabled()
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_toggle_dynamic_color -> {
                val currentlyEnabled = themePrefs.isDynamicColorEnabled()
                val newValue = !currentlyEnabled
                themePrefs.setDynamicColorEnabled(newValue)
                item.isChecked = newValue
                // Inform user if unsupported (pre-Android 12) and revert preference effect until restart
                if (!DynamicColors.isDynamicColorAvailable()) {
                    Toast.makeText(this, getString(R.string.dynamic_colors_unavailable), Toast.LENGTH_SHORT).show()
                }
                // Recreate to apply theme change if available
                recreate()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}