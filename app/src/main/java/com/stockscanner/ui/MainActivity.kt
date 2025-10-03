package com.stockscanner.ui

import android.os.Bundle
import android.view.MotionEvent
import androidx.lifecycle.lifecycleScope
import com.google.android.material.snackbar.Snackbar
import javax.inject.Inject
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import com.stockscanner.domain.session.SessionManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.stockscanner.R
import com.stockscanner.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

/**
 * MainActivity for Weekly Stock Scanner Application.
 * 
 * Provides Material Design 3 navigation and theming for:
 * - Navigation Component integration
 * - Material Design 3 theme application
 * - Action bar setup with navigation
 * - Edge-to-edge display support
 * - Proper lifecycle management
 * 
 * Constitutional Requirements:
 * - Clean mobile interface with intuitive navigation
 * - Material Design 3 components and theming
 * - Responsive across screen sizes and orientations
 * - Proper Android lifecycle management
 * 
 * Navigation Flow:
 * - Default: MainFragment (scanner execution)
 * - Configuration: ConfigurationFragment (settings)
 * - Automatic navigation based on user state
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var appBarConfiguration: AppBarConfiguration
    private lateinit var binding: ActivityMainBinding
    @Inject lateinit var sessionManager: SessionManager
    private var activeSessionToken: String? = null // TODO: wire actual token from Authentication flow

    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        val navController = findNavController(R.id.nav_host_fragment_content_main)
        appBarConfiguration = AppBarConfiguration(navController.graph)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // Start session monitoring (30 min default)
        sessionManager.start()
        observeSessionTimeout()
    }

    private fun observeSessionTimeout() {
        lifecycleScope.launch {
            sessionManager.timedOut.collectLatest { timedOut ->
                if (timedOut) {
                    // Show logout snackbar placeholder; actual logout wiring needed
                    Snackbar.make(binding.root, getString(R.string.auth_required), Snackbar.LENGTH_LONG).show()
                    // TODO: trigger logout & navigate to auth screen when implemented
                }
            }
        }
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        // Record user activity to reset inactivity countdown
        sessionManager.recordActivity()
        return super.dispatchTouchEvent(ev)
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_content_main)
        return navController.navigateUp(appBarConfiguration)
                || super.onSupportNavigateUp()
    }
}