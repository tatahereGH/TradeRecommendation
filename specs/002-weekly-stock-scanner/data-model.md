# Data Model: Weekly Stock Scanner Mobile Application

**Date**: 2025-09-28  
**Feature**: Weekly Stock Scanner Mobile Application  
**Phase**: 1 - Data Model Design

## Entity Relationship Overview

```
┌─────────────┐    1:1    ┌─────────────────┐    1:n    ┌─────────────┐
│    User     │◄─────────►│  Configuration  │◄─────────►│  ScanResult │
│             │           │                 │           │             │
└─────────────┘           └─────────────────┘           └─────────────┘
                                    │                           │
                                    │ 1:n                      │
                                    ▼                          │
                            ┌─────────────────┐                │
                            │   WatchlistItem │                │
                            │                 │                │
                            └─────────────────┘                │
                                                               │
                            ┌─────────────────┐    1:1        │
                            │     Report      │◄──────────────┘
                            │                 │
                            └─────────────────┘
```

## Core Entities

### User
**Purpose**: Authenticated application user with personalized settings and secure access
**Lifecycle**: Created on first authentication, persists for application lifetime

| Attribute | Type | Constraints | Description |
|-----------|------|-------------|-------------|
| `user_id` | String | Primary Key, NOT NULL | Unique identifier from secure environment credentials |
| `display_name` | String | NOT NULL | User-friendly name for UI display |
| `created_at` | DateTime | NOT NULL, Default: CURRENT_TIMESTAMP | Account creation timestamp |
| `last_login` | DateTime | Nullable | Most recent authentication timestamp |
| `session_token` | String | Nullable, Encrypted | JWT token for session management |
| `session_expires` | DateTime | Nullable | Session expiration for security timeout |

**Security Constraints**:
- `user_id` must be derived from secure environment credentials
- `session_token` must be encrypted at rest using device keystore
- No personally identifiable information stored beyond display name

### Configuration
**Purpose**: User's persistent application settings including watchlist and email preferences
**Lifecycle**: Created on first save, updated on each configuration change

| Attribute | Type | Constraints | Description |
|-----------|------|-------------|-------------|
| `config_id` | String | Primary Key | UUID for configuration instance |
| `user_id` | String | Foreign Key, NOT NULL | Reference to User.user_id |
| `email_address` | String | NOT NULL, Email Format | Report recipient email address |
| `max_watchlist_size` | Integer | Default: 50, Range: 1-500 | Configurable limit for performance scaling |
| `created_at` | DateTime | NOT NULL | Configuration creation timestamp |
| `updated_at` | DateTime | NOT NULL | Last modification timestamp |
| `is_active` | Boolean | Default: TRUE | Current configuration indicator |

**Security Constraints**:
- `email_address` must be encrypted at rest
- All configuration changes must generate audit log entries
- Only one active configuration per user

**Validation Rules**:
- Email address must pass RFC 5322 validation
- `max_watchlist_size` must be within configurable application limits

### WatchlistItem
**Purpose**: Individual stock ticker within user's configuration
**Lifecycle**: Created/deleted on configuration updates, validated on access

| Attribute | Type | Constraints | Description |
|-----------|------|-------------|-------------|
| `item_id` | String | Primary Key | UUID for watchlist item |
| `config_id` | String | Foreign Key, NOT NULL | Reference to Configuration.config_id |
| `ticker_symbol` | String | NOT NULL, 1-10 chars, Uppercase | Stock ticker symbol (e.g., "AAPL") |
| `added_at` | DateTime | NOT NULL | When ticker was added to watchlist |
| `validation_status` | Enum | NOT NULL | VALID, INVALID, DELISTED, UNKNOWN |
| `last_validated` | DateTime | Nullable | Most recent ticker validation timestamp |

**Validation Rules**:
- `ticker_symbol` must be 1-10 uppercase alphanumeric characters
- Duplicate tickers within same configuration not allowed
- Invalid tickers silently excluded from scans per clarification requirement

### ScanResult
**Purpose**: Technical analysis outcome for a specific stock in a scan execution
**Lifecycle**: Created during scan execution, persists for reporting and audit

| Attribute | Type | Constraints | Description |
|-----------|------|-------------|-------------|
| `result_id` | String | Primary Key | UUID for scan result |
| `config_id` | String | Foreign Key, NOT NULL | Configuration used for scan |
| `ticker_symbol` | String | NOT NULL | Stock symbol analyzed |
| `scan_timestamp` | DateTime | NOT NULL | When analysis was performed |
| `close_price` | Decimal | Nullable, Precision: 10,4 | Weekly closing price |
| `ema_200` | Decimal | Nullable, Precision: 10,4 | 200-period EMA value |
| `macd_histogram` | Decimal | Nullable, Precision: 10,6 | MACD histogram value |
| `buy_signal` | Boolean | NOT NULL | Whether stock meets criteria |
| `data_source` | String | NOT NULL | API source used (Alpha Vantage, Yahoo) |
| `processing_status` | Enum | NOT NULL | SUCCESS, API_ERROR, CALC_ERROR, INVALID_TICKER |

**Business Rules**:
- `buy_signal` = TRUE when (`close_price` > `ema_200`) AND (`macd_histogram` > 0)
- Results with `processing_status` != SUCCESS excluded from reports
- Historical results retained for audit trail

### Report
**Purpose**: Email communication containing formatted scan results
**Lifecycle**: Created after each scan completion, tracks delivery status

| Attribute | Type | Constraints | Description |
|-----------|------|-------------|-------------|
| `report_id` | String | Primary Key | UUID for report instance |
| `config_id` | String | Foreign Key, NOT NULL | Configuration that triggered report |
| `generated_at` | DateTime | NOT NULL | Report generation timestamp |
| `email_sent_at` | DateTime | Nullable | Successful email delivery timestamp |
| `recipient_email` | String | NOT NULL, Encrypted | Email address where report was sent |
| `qualifying_stocks` | Integer | NOT NULL, Default: 0 | Count of stocks meeting criteria |
| `total_analyzed` | Integer | NOT NULL | Total stocks successfully processed |
| `report_html` | Text | NOT NULL, Encrypted | HTML content of email report |
| `delivery_status` | Enum | NOT NULL | PENDING, SENT, FAILED, RETRY |
| `error_message` | String | Nullable | Delivery failure details if applicable |

**Security Constraints**:
- `recipient_email` and `report_html` must be encrypted at rest
- Report content must not expose sensitive API keys or internal data
- Failed reports require retry mechanism with exponential backoff

## Calculated Fields

### Technical Indicators
**200-Period EMA Calculation**:
```
EMA_today = (Close_price × 2/(200+1)) + (EMA_yesterday × (1 - 2/(200+1)))
```

**Custom MACD Calculation**:
```
Fast_EMA = EMA_100(Close_prices)
Slow_EMA = EMA_200(Close_prices)  
MACD_Line = Fast_EMA - Slow_EMA
Signal_Line = EMA_50(MACD_Line)
MACD_Histogram = MACD_Line - Signal_Line
```

**Buy Signal Logic**:
```
Buy_Signal = (Close_Price > EMA_200) AND (MACD_Histogram > 0)
```

## Data Storage Schema (SQLCipher)

### Database Configuration
- **Engine**: SQLite 3.x with SQLCipher encryption
- **Encryption**: AES-256 encryption with device keystore integration
- **File Location**: Application private directory
- **Backup Strategy**: Encrypted local backup on configuration changes

### Indexes for Performance
```sql
-- User lookup optimization
CREATE INDEX idx_user_session ON User(session_token) WHERE session_token IS NOT NULL;

-- Configuration queries
CREATE INDEX idx_config_user_active ON Configuration(user_id, is_active);

-- Watchlist validation
CREATE INDEX idx_watchlist_config ON WatchlistItem(config_id, validation_status);

-- Scan result queries
CREATE INDEX idx_scanresult_config_timestamp ON ScanResult(config_id, scan_timestamp);

-- Report tracking
CREATE INDEX idx_report_config_generated ON Report(config_id, generated_at);
```

### Data Retention Policy
- **User Data**: Retained for lifetime of application installation
- **Scan Results**: Keep last 30 days for audit trail, configurable retention
- **Reports**: Keep last 10 reports per user for history tracking
- **Session Tokens**: Automatic cleanup on expiration

## Data Validation Rules

### Input Validation
1. **Ticker Symbols**: 1-10 uppercase alphanumeric, no special characters
2. **Email Addresses**: RFC 5322 compliant format validation
3. **Numeric Values**: Range and precision validation for financial data
4. **Date/Time**: UTC timestamps for consistency across time zones

### Business Logic Validation
1. **Watchlist Size**: Enforced by configurable `max_watchlist_size` setting
2. **Duplicate Prevention**: No duplicate tickers in same configuration
3. **Data Freshness**: API data must be within acceptable age limits
4. **Calculation Accuracy**: Mathematical results validated against known test cases

## Data Migration Strategy

### Version 1.0.0 (Initial Schema)
- Create all base tables with encryption
- Establish foreign key relationships
- Initialize default configuration limits
- Set up audit logging framework

### Future Schema Evolution
- Additive changes preferred (new columns, indexes)
- Backward compatibility for mobile app updates  
- Encrypted backup before schema migrations
- Rollback capability for failed migrations

## Security Implementation

### Encryption Strategy
- **Database Level**: SQLCipher with AES-256 encryption
- **Field Level**: Additional encryption for PII (email addresses, report content)
- **Key Management**: Device secure keystore integration
- **Key Rotation**: Periodic key rotation capability

### Access Control
- **Authentication Required**: All data operations require valid session
- **User Isolation**: Strict user_id filtering on all queries
- **Audit Logging**: All data modifications logged with timestamps
- **Data Sanitization**: Input sanitization before database operations

## Testing Strategy

### Unit Testing Coverage
- **Entity Validation**: All constraint and business rule validation
- **Calculation Accuracy**: Technical indicator calculations with known datasets
- **Encryption/Decryption**: Data storage and retrieval verification
- **Migration Scripts**: Schema evolution and rollback testing

### Integration Testing Focus
- **Cross-Entity Operations**: Configuration changes affecting scan results
- **Data Consistency**: Referential integrity across related entities
- **Performance Testing**: Large watchlist handling and query optimization
- **Security Validation**: Encryption verification and access control testing

---

**Data Model Complete**: All entities designed with security-first principles, configurable scaling, and comprehensive validation rules. Ready for contract definition and API design.