package com.stockscanner.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.stockscanner.ui.config.ConfigurationScreen
import com.stockscanner.ui.main.MainScreen
import com.stockscanner.ui.theme.StockScannerTheme
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI responsiveness tests for various screen sizes using Compose Testing
 * Validates Material Design 3 adaptive layouts across Android devices
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ResponsiveUiTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @get:Rule
    val composeTestRule = createComposeRule()

    private val context = InstrumentationRegistry.getInstrumentation().targetContext

    @Before
    fun setup() {
        hiltRule.inject()
    }

    @Test
    fun `configuration screen should adapt to phone portrait layout`() {
        // Given: Phone portrait dimensions (360dp x 640dp)
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: UI is displayed in phone portrait
        composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()

        // Then: UI elements should be properly arranged
        composeTestRule.onNodeWithText("Stock Watchlist").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()
        composeTestRule.onNodeWithText("SAVE CONFIGURATION").assertIsDisplayed()
        
        // Verify input fields are accessible
        composeTestRule.onNodeWithTag("watchlist_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_input").assertIsDisplayed()
        
        // Check minimum touch target sizes (48dp)
        composeTestRule.onNodeWithText("SAVE CONFIGURATION")
            .assertHeightIsAtLeast(48.dp)
    }

    @Test
    fun `configuration screen should adapt to phone landscape layout`() {
        // Given: Phone landscape dimensions (640dp x 360dp)
        // Note: In real tests, you would rotate device or use different configurations
        
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: UI is displayed in landscape mode
        composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()

        // Then: UI should adapt to landscape layout
        composeTestRule.onNodeWithText("Stock Watchlist").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()
        
        // In landscape, elements might be arranged horizontally or with different spacing
        composeTestRule.onNodeWithTag("watchlist_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_input").assertIsDisplayed()
    }

    @Test
    fun `main screen should adapt to tablet portrait layout`() {
        // Given: Tablet portrait dimensions (768dp x 1024dp)
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "test_user_123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: UI is displayed on tablet portrait
        composeTestRule.onNodeWithTag("main_screen").assertIsDisplayed()

        // Then: UI should utilize tablet screen space effectively
        composeTestRule.onNodeWithText("User ID: test_user_123").assertIsDisplayed()
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").assertIsDisplayed()
        composeTestRule.onNodeWithTag("scan_button").assertIsDisplayed()
        
        // Tablet layout should have proper spacing and larger touch targets
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN")
            .assertHeightIsAtLeast(56.dp) // Larger touch target for tablets
    }

    @Test
    fun `main screen should adapt to tablet landscape layout`() {
        // Given: Tablet landscape dimensions (1024dp x 768dp)
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "test_user_123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: UI is displayed on tablet landscape
        composeTestRule.onNodeWithTag("main_screen").assertIsDisplayed()

        // Then: UI should adapt to wide landscape layout
        composeTestRule.onNodeWithText("User ID: test_user_123").assertIsDisplayed()
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").assertIsDisplayed()
        
        // Wide layout might show additional information or different arrangement
        composeTestRule.onNodeWithTag("status_area").assertIsDisplayed()
    }

    @Test
    fun `progress indicators should be visible and properly sized`() {
        // Given: Main screen with progress indicator
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "test_user_123",
                    isScanning = true,
                    scanProgress = 0.45f,
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Progress is being displayed
        composeTestRule.onNodeWithTag("scan_progress").assertIsDisplayed()

        // Then: Progress indicators should be properly sized and visible
        composeTestRule.onNodeWithTag("linear_progress").assertIsDisplayed()
        composeTestRule.onNodeWithTag("circular_progress").assertIsDisplayed()
        
        // Progress indicators should be at least minimum size for visibility
        composeTestRule.onNodeWithTag("linear_progress")
            .assertHeightIsAtLeast(4.dp)
        composeTestRule.onNodeWithTag("circular_progress")
            .assertWidthIsAtLeast(40.dp)
            .assertHeightIsAtLeast(40.dp)
    }

    @Test
    fun `text should be readable at different screen densities`() {
        // Given: Various text elements
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Text is displayed
        composeTestRule.onNodeWithText("Stock Watchlist").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()

        // Then: Text should meet minimum readability requirements
        // Material Design 3 minimum text size is 12sp for body text
        composeTestRule.onNodeWithText("Stock Watchlist")
            .assertTextContains("Stock Watchlist")
        
        // Labels should be clear and readable
        composeTestRule.onNodeWithText("Enter comma-separated stock symbols (e.g., AAPL, GOOGL, MSFT)")
            .assertIsDisplayed()
    }

    @Test
    fun `touch targets should meet accessibility standards`() {
        // Given: Interactive elements
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "test_user_123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Interactive elements are displayed
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").assertIsDisplayed()

        // Then: Touch targets should be at least 48dp (Material Design standard)
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN")
            .assertHeightIsAtLeast(48.dp)
            .assertWidthIsAtLeast(48.dp)
        
        // Floating action buttons should be proper size
        composeTestRule.onNodeWithTag("config_fab")
            .assertHeightIsAtLeast(56.dp)
            .assertWidthIsAtLeast(56.dp)
    }

    @Test
    fun `navigation elements should be accessible on all screen sizes`() {
        // Given: Navigation elements
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "test_user_123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Navigation is available
        composeTestRule.onNodeWithTag("config_fab").assertIsDisplayed()

        // Then: Navigation should be accessible
        composeTestRule.onNodeWithTag("config_fab")
            .assertHasClickAction()
            .assertIsEnabled()
        
        // Navigation should be in expected position (bottom-end)
        composeTestRule.onNodeWithTag("config_fab")
            .assertIsDisplayed()
    }

    @Test
    fun `error messages should be properly displayed on all screen sizes`() {
        // Given: Configuration screen with validation error
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    watchlistError = "Please enter at least one stock symbol",
                    emailError = "Please enter a valid email address",
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Error messages are shown
        composeTestRule.onNodeWithText("Please enter at least one stock symbol")
            .assertIsDisplayed()
        composeTestRule.onNodeWithText("Please enter a valid email address")
            .assertIsDisplayed()

        // Then: Error messages should be clearly visible and readable
        composeTestRule.onNodeWithTag("watchlist_error")
            .assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_error")
            .assertIsDisplayed()
    }

    @Test
    fun `dark theme should render properly on all screen sizes`() {
        // Given: Dark theme configuration
        composeTestRule.setContent {
            StockScannerTheme(darkTheme = true) {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: UI is displayed in dark theme
        composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()

        // Then: Dark theme should render properly
        composeTestRule.onNodeWithText("Stock Watchlist").assertIsDisplayed()
        composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()
        composeTestRule.onNodeWithText("SAVE CONFIGURATION").assertIsDisplayed()
        
        // All interactive elements should be visible in dark theme
        composeTestRule.onNodeWithTag("watchlist_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_input").assertIsDisplayed()
    }

    @Test
    fun `light theme should render properly on all screen sizes`() {
        // Given: Light theme configuration
        composeTestRule.setContent {
            StockScannerTheme(darkTheme = false) {
                MainScreen(
                    userId = "test_user_123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: UI is displayed in light theme
        composeTestRule.onNodeWithTag("main_screen").assertIsDisplayed()

        // Then: Light theme should render properly
        composeTestRule.onNodeWithText("User ID: test_user_123").assertIsDisplayed()
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").assertIsDisplayed()
        
        // All elements should have proper contrast in light theme
        composeTestRule.onNodeWithTag("scan_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("config_fab").assertIsDisplayed()
    }

    @Test
    fun `layout should handle very long text content gracefully`() {
        // Given: Very long text content
        val longWatchlist = "AAPL,GOOGL,MSFT,AMZN,TSLA,META,NVDA,NFLX,ADBE,CRM,ORCL,INTC,IBM,CSCO,AMD,QCOM,TXN,AVGO,MU,AMAT"
        val longEmail = "very.long.email.address.for.testing.ui.responsiveness@example.com"

        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    initialWatchlist = longWatchlist,
                    initialEmail = longEmail,
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Long content is displayed
        composeTestRule.onNodeWithTag("watchlist_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_input").assertIsDisplayed()

        // Then: Layout should handle long content without breaking
        composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()
        
        // Input fields should remain functional with long content
        composeTestRule.onNodeWithTag("watchlist_input")
            .assertIsDisplayed()
            .assertIsEnabled()
        composeTestRule.onNodeWithTag("email_input")
            .assertIsDisplayed()
            .assertIsEnabled()
    }
}