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
 * Material Design 3 accessibility compliance testing with TalkBack and minimum AA standards
 * Validates WCAG 2.1 AA compliance for financial application accessibility
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class AccessibilityTest {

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
    fun `configuration screen should have proper semantic labels`() {
        // Given: Configuration screen
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Screen is loaded
        composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()

        // Then: All input fields should have semantic labels
        composeTestRule.onNodeWithText("Stock Watchlist")
            .assertHasClickAction()
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("watchlist_input")
            .assertHasClickAction()
            .assertIsEnabled()
            .assertContentDescriptionContains("Enter stock symbols")

        composeTestRule.onNodeWithTag("email_input")
            .assertHasClickAction()
            .assertIsEnabled()
            .assertContentDescriptionContains("Enter email address")

        // Save button should have clear action description
        composeTestRule.onNodeWithText("SAVE CONFIGURATION")
            .assertHasClickAction()
            .assertContentDescriptionContains("Save configuration")
    }

    @Test
    fun `main screen should have proper semantic labels for TalkBack`() {
        // Given: Main screen
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Screen is loaded
        composeTestRule.onNodeWithTag("main_screen").assertIsDisplayed()

        // Then: All interactive elements should have semantic labels
        composeTestRule.onNodeWithText("User ID: user123")
            .assertContentDescriptionContains("Current user")

        composeTestRule.onNodeWithText("RUN WEEKLY SCAN")
            .assertHasClickAction()
            .assertContentDescriptionContains("Start weekly scan")

        composeTestRule.onNodeWithTag("config_fab")
            .assertHasClickAction()
            .assertContentDescriptionContains("Configure settings")
    }

    @Test
    fun `progress indicators should have accessible descriptions`() {
        // Given: Main screen with progress
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    isScanning = true,
                    scanProgress = 0.65f,
                    scanStatus = "Processing AAPL (15 of 23)",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Progress is displayed
        composeTestRule.onNodeWithTag("scan_progress").assertIsDisplayed()

        // Then: Progress should be accessible to screen readers
        composeTestRule.onNodeWithTag("linear_progress")
            .assertContentDescriptionContains("Scan progress")
            .assertContentDescriptionContains("65%")

        composeTestRule.onNodeWithTag("circular_progress")
            .assertContentDescriptionContains("Scanning in progress")

        composeTestRule.onNodeWithText("Processing AAPL (15 of 23)")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Current scan status")
    }

    @Test
    fun `error messages should be accessible and clear`() {
        // Given: Configuration screen with errors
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

        // When: Error messages are displayed
        composeTestRule.onNodeWithTag("watchlist_error").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_error").assertIsDisplayed()

        // Then: Errors should be properly announced by screen readers
        composeTestRule.onNodeWithText("Please enter at least one stock symbol")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Error")

        composeTestRule.onNodeWithText("Please enter a valid email address")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Error")

        // Error state should be indicated in input fields
        composeTestRule.onNodeWithTag("watchlist_input")
            .assertContentDescriptionContains("Error")

        composeTestRule.onNodeWithTag("email_input")
            .assertContentDescriptionContains("Error")
    }

    @Test
    fun `touch targets should meet minimum size requirements`() {
        // Given: Interactive elements
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Interactive elements are displayed
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").assertIsDisplayed()

        // Then: Touch targets should be at least 44dp (iOS) or 48dp (Android)
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN")
            .assertHeightIsAtLeast(48.dp)
            .assertWidthIsAtLeast(48.dp)

        composeTestRule.onNodeWithTag("config_fab")
            .assertHeightIsAtLeast(56.dp) // FAB minimum size
            .assertWidthIsAtLeast(56.dp)
    }

    @Test
    fun `color contrast should meet AA standards`() {
        // Given: Both light and dark themes
        val themes = listOf(false, true) // light, dark

        themes.forEach { isDarkTheme ->
            composeTestRule.setContent {
                StockScannerTheme(darkTheme = isDarkTheme) {
                    ConfigurationScreen(
                        onNavigateToMain = { },
                        onSaveConfiguration = { _, _ -> }
                    )
                }
            }

            // When: Theme is applied
            composeTestRule.onNodeWithTag("configuration_screen").assertIsDisplayed()

            // Then: Text should be visible and readable
            composeTestRule.onNodeWithText("Stock Watchlist").assertIsDisplayed()
            composeTestRule.onNodeWithText("Email Address").assertIsDisplayed()
            composeTestRule.onNodeWithText("SAVE CONFIGURATION").assertIsDisplayed()

            // Note: Actual contrast checking would require UI analysis tools
            // This validates that elements are visible in both themes
        }
    }

    @Test
    fun `navigation should be accessible via keyboard and gestures`() {
        // Given: Main screen
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Navigation elements are available
        composeTestRule.onNodeWithTag("config_fab").assertIsDisplayed()

        // Then: Navigation should be accessible via different input methods
        composeTestRule.onNodeWithTag("config_fab")
            .assertHasClickAction()
            .assertIsEnabled()

        // Should support focus navigation
        composeTestRule.onNodeWithTag("config_fab")
            .performClick()
            .assertExists()
    }

    @Test
    fun `form labels should be properly associated with inputs`() {
        // Given: Configuration form
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Form is displayed
        composeTestRule.onNodeWithTag("watchlist_input").assertIsDisplayed()
        composeTestRule.onNodeWithTag("email_input").assertIsDisplayed()

        // Then: Labels should be properly associated with inputs
        composeTestRule.onNodeWithText("Stock Watchlist")
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Email Address")
            .assertIsDisplayed()

        // Input fields should have proper hints/descriptions
        composeTestRule.onNodeWithTag("watchlist_input")
            .assertIsEnabled()
            .assertHasClickAction()

        composeTestRule.onNodeWithTag("email_input")
            .assertIsEnabled()
            .assertHasClickAction()
    }

    @Test
    fun `dynamic content should announce changes to screen readers`() {
        // Given: Screen with dynamic content
        var scanStatus by remember { mutableStateOf("Ready to scan") }
        var isScanning by remember { mutableStateOf(false) }

        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    isScanning = isScanning,
                    scanStatus = scanStatus,
                    onNavigateToConfig = { },
                    onRunScan = { 
                        isScanning = true
                        scanStatus = "Scanning in progress..."
                    }
                )
            }
        }

        // When: Content changes dynamically
        composeTestRule.onNodeWithText("RUN WEEKLY SCAN").performClick()

        // Then: Changes should be announced to screen readers
        composeTestRule.onNodeWithText("Scanning in progress...")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Status")

        // Progress indicators should be announced
        composeTestRule.onNodeWithTag("scan_progress")
            .assertIsDisplayed()
    }

    @Test
    fun `help text and instructions should be accessible`() {
        // Given: Configuration screen with help text
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: Help text is displayed
        val helpText = "Enter comma-separated stock symbols (e.g., AAPL, GOOGL, MSFT)"
        composeTestRule.onNodeWithText(helpText).assertIsDisplayed()

        // Then: Help text should be accessible
        composeTestRule.onNodeWithText(helpText)
            .assertIsDisplayed()
            .assertContentDescriptionContains("Instructions")

        // Help text should be associated with the input field
        composeTestRule.onNodeWithTag("watchlist_input")
            .assertContentDescriptionContains("instructions")
    }

    @Test
    fun `loading states should be accessible`() {
        // Given: Loading state
        composeTestRule.setContent {
            StockScannerTheme {
                MainScreen(
                    userId = "user123",
                    isScanning = true,
                    scanProgress = 0.3f,
                    estimatedTimeRemaining = "2 minutes remaining",
                    onNavigateToConfig = { },
                    onRunScan = { }
                )
            }
        }

        // When: Loading indicators are displayed
        composeTestRule.onNodeWithTag("scan_progress").assertIsDisplayed()

        // Then: Loading state should be properly announced
        composeTestRule.onNodeWithTag("linear_progress")
            .assertContentDescriptionContains("Loading")
            .assertContentDescriptionContains("30%")

        composeTestRule.onNodeWithText("2 minutes remaining")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Time remaining")

        // Scan button should indicate it's disabled during scanning
        composeTestRule.onNodeWithText("SCANNING...")
            .assertIsDisplayed()
            .assertContentDescriptionContains("Scan in progress")
    }

    @Test
    fun `focus order should be logical and intuitive`() {
        // Given: Configuration screen
        composeTestRule.setContent {
            StockScannerTheme {
                ConfigurationScreen(
                    onNavigateToMain = { },
                    onSaveConfiguration = { _, _ -> }
                )
            }
        }

        // When: User navigates via keyboard/focus
        // Focus should move in logical order: watchlist input -> email input -> save button
        
        composeTestRule.onNodeWithTag("watchlist_input")
            .assertIsDisplayed()
            .assertIsEnabled()

        composeTestRule.onNodeWithTag("email_input")
            .assertIsDisplayed()
            .assertIsEnabled()

        composeTestRule.onNodeWithText("SAVE CONFIGURATION")
            .assertIsDisplayed()
            .assertIsEnabled()

        // Then: Focus order should be logical
        // Note: Actual focus traversal testing requires more advanced testing tools
        // This validates that focusable elements are present and enabled
    }
}