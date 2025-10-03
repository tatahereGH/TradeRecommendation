This is the revised project blueprint, focused purely on the functional requirements and high-level architecture, with all specific library names removed.

**🚀 IMPLEMENTATION STATUS: Phase 3.4 COMPLETE - UI Layer Fully Implemented**
- ✅ **Phase 3.1**: Android project setup with MVVM architecture, dependencies, and configuration
- ✅ **Phase 3.2**: Test-first development with comprehensive contract and integration tests
- ✅ **Phase 3.3**: Core implementation with all entities, repositories, and business logic
- ✅ **Phase 3.4**: User Interface layer with Material Design 3, ViewModels, and navigation
- ⏳ **Phase 3.5**: Integration (Next) - Wire repositories to services and implement UI progress tracking
- ⏳ **Phase 3.6**: Polish (Pending) - Performance optimization, security audit, and build configuration
- 📋 See [ARCHITECTURE.md](./ARCHITECTURE.md) and [README.md](./README.md) for complete implementation details

***

## Project: Weekly Stock Scanner (Mobile Application)

**GOAL:** Create a cross-platform mobile application that executes a weekly technical analysis screen for a custom watchlist and manages user configuration settings using a persistent, personalized storage system.

**CORE STRATEGY (Weekly Buy Signal):**
The stock must satisfy both the Trend Filter AND the Momentum Filter on the '1wk' (weekly) time interval.

1.  **Trend Filter (Long-Term Direction):**
    * Weekly Close Price > 200-period Exponential Moving Average (EMA).

2.  **Momentum Filter (Recent Strength):**
    * Custom MACD Histogram > 0.
    * *MACD Parameters:* Use custom settings for long-term charting: Fast EMA (100), Slow EMA (200), Signal EMA (50).

**TECHNICAL REQUIREMENTS (Framework/Architecture):**

1.  **User Interface (GUI):**
    * **Structure:** The application must utilize a multi-screen navigation system with two main views.
    * **Screens:**
        * **Configuration Screen (Start View):**
            1.  An input field for the **comma-separated list of stock tickers** (e.g., "AAPL, MSFT, GOOG").
            2.  An input field for the **report recipient email address**.
            3.  A prominent **"SAVE CONFIGURATION"** button to persist settings.
            4.  A navigation button to move to the Main Screen.
        * **Main Screen:** Contains the **"RUN WEEKLY SCAN"** button and a status message area.
    * **User Status:** The current authenticated **User ID** must be clearly displayed on the Main Screen.

2.  **Data Persistence and User Management:**
    * **Authentication:** The application must manage user identification and authentication using available environment credentials to ensure personalized data storage and security.
    * **Configuration Storage (MANDATORY):**
        * User settings (tickers and email) must be saved to a **persistent, personalized storage solution** upon saving.
        * Configuration data must be automatically loaded from this storage solution upon application startup to pre-populate the Configuration Screen fields.

3.  **Execution and Data Handling:**
    * **Asynchronous Operations:** The entire scanning function must run **asynchronously** to prevent the mobile interface from freezing during data retrieval and calculation.
    * **Data Source:** The app must fetch historical stock data from a reliable financial data source.
    * **Watchlist:** The scan must use the ticker list loaded dynamically from the persistent user settings.
    * **Analysis:** Implement the required technical analysis calculations (EMA and custom MACD) using a robust data analysis library.

4.  **Reporting:**
    * **Scanning Function:** A central function must handle data retrieval, analysis, and report generation.
    * **Email Report:** The app must generate and send a single, comprehensive email to the **user-defined email address** containing:
        * The list of all stocks where The Buy Signal is TRUE.
        * The weekly Close Price, 200 EMA value, and MACD Histogram value for each qualifying stock, formatted neatly as an HTML table within the email body.