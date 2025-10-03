# Configuration Service Contract

**Service**: Configuration Service  
**Purpose**: Persistent user configuration management with encryption  
**Security Level**: HIGH - Personal financial watchlist data

## Interface Definition

### `saveConfiguration()`
**Purpose**: Persist user configuration settings with encryption and validation

**Input**:
```typescript
interface SaveConfigurationRequest {
  userId: string;                             // Authenticated user identifier
  configuration: {
    emailAddress: string;                     // Report recipient email (encrypted)
    tickerSymbols: string[];                  // Stock watchlist (validated)
    maxWatchlistSize: number;                 // Performance scaling limit
  };
  sessionToken: string;                       // Valid session for authorization
}
```

**Output**:
```typescript
interface SaveConfigurationResponse {
  success: boolean;
  configurationId?: string;                   // UUID for saved configuration
  validationResults: {
    validTickers: string[];                   // Successfully validated symbols
    invalidTickers: string[];                 // Invalid symbols to be excluded
    emailValid: boolean;                      // Email format validation result
  };
  error?: {
    code: 'VALIDATION_FAILED' | 'ENCRYPTION_ERROR' | 'STORAGE_ERROR' | 'UNAUTHORIZED';
    message: string;
    details?: ValidationError[];
  };
}

interface ValidationError {
  field: string;
  value: string;
  reason: string;
}
```

**Validation Requirements**:
- Email address must pass RFC 5322 validation
- Ticker symbols: 1-10 uppercase alphanumeric characters only
- Maximum watchlist size must be within configured application limits
- No duplicate ticker symbols in same configuration
- Session token must be valid and non-expired

**Security Requirements**:
- Email address encrypted using device keystore before storage
- Configuration changes must generate audit log entries
- All database operations use encrypted SQLCipher storage
- User isolation enforced through session validation

---

### `loadConfiguration()`
**Purpose**: Retrieve and decrypt user's current configuration settings

**Input**:
```typescript
interface LoadConfigurationRequest {
  userId: string;                             // Authenticated user identifier
  sessionToken: string;                       // Valid session for authorization
}
```

**Output**:
```typescript
interface LoadConfigurationResponse {
  success: boolean;
  configuration?: {
    configurationId: string;                  // Current configuration UUID
    emailAddress: string;                     // Decrypted email address
    tickerSymbols: string[];                  // Current watchlist
    maxWatchlistSize: number;                 // Current scaling limit
    lastUpdated: Date;                        // Configuration modification timestamp
  };
  error?: {
    code: 'NOT_FOUND' | 'DECRYPTION_ERROR' | 'UNAUTHORIZED';
    message: string;
  };
}
```

**Security Requirements**:
- Decrypt email address using device keystore
- Verify user authorization before data access
- Audit log entry for configuration access
- No sensitive data in error messages or logs

---

### `validateTickerSymbols()`
**Purpose**: Validate stock ticker symbols against external data sources

**Input**:
```typescript
interface TickerValidationRequest {
  tickerSymbols: string[];                    // Symbols to validate
  sessionToken: string;                       // Valid session for authorization
}
```

**Output**:
```typescript
interface TickerValidationResponse {
  validationResults: TickerValidation[];
  rateLimitInfo: {
    remaining: number;                        // API calls remaining
    resetTime: Date;                          // Rate limit reset timestamp
  };
}

interface TickerValidation {
  symbol: string;                             // Ticker symbol checked
  status: 'VALID' | 'INVALID' | 'DELISTED' | 'UNKNOWN';
  lastChecked: Date;                          // Validation timestamp
  dataSource: 'Alpha Vantage' | 'Yahoo Finance';
  errorMessage?: string;                      // Details if validation failed
}
```

**API Integration Requirements**:
- Use Alpha Vantage as primary source with Yahoo Finance fallback
- Implement rate limiting queue to respect API constraints
- Cache validation results for 24 hours to minimize API calls
- Handle network timeouts with exponential backoff retry

---

### `getConfigurationHistory()`
**Purpose**: Retrieve historical configuration changes for audit purposes

**Input**:
```typescript
interface ConfigurationHistoryRequest {
  userId: string;                             // Authenticated user identifier
  sessionToken: string;                       // Valid session for authorization
  limit?: number;                             // Maximum records to return (default: 10)
}
```

**Output**:
```typescript
interface ConfigurationHistoryResponse {
  success: boolean;
  history?: ConfigurationHistoryEntry[];
  error?: {
    code: 'UNAUTHORIZED' | 'SYSTEM_ERROR';
    message: string;
  };
}

interface ConfigurationHistoryEntry {
  configurationId: string;                    // Configuration version UUID
  timestamp: Date;                            // Change timestamp
  changeType: 'CREATE' | 'UPDATE' | 'DELETE';
  changedFields: string[];                    // Fields that were modified
  tickerCount: number;                        // Watchlist size at time of change
}
```

**Audit Requirements**:
- All configuration modifications must be logged
- Encrypted storage for audit trail data
- Retention policy: keep last 30 days of changes
- No sensitive data (email content) in history logs

## Data Flow

### Configuration Save Process
1. **Authentication**: Validate session token and user authorization
2. **Input Validation**: Validate email format and ticker symbols
3. **Ticker Validation**: Check symbols against external APIs (async)
4. **Encryption**: Encrypt sensitive data using device keystore
5. **Storage**: Save to encrypted SQLCipher database
6. **Audit Logging**: Record configuration change with metadata
7. **Response**: Return success status with validation results

### Configuration Load Process
1. **Authentication**: Validate session token and user authorization
2. **Database Query**: Retrieve encrypted configuration data
3. **Decryption**: Decrypt email address using device keystore
4. **Audit Logging**: Record configuration access event
5. **Response**: Return decrypted configuration data

## Error Handling

### Validation Errors
- **Invalid Email**: Return specific validation failure details
- **Invalid Tickers**: List invalid symbols but continue with valid ones
- **Size Limits**: Reject entire request if exceeds maximum watchlist size
- **Duplicate Tickers**: Remove duplicates automatically and notify user

### Security Errors
- **Unauthorized Access**: Return generic error, log detailed security event
- **Encryption Failures**: Fail secure, return system error message
- **Session Expired**: Return session invalid, require re-authentication

### System Errors
- **Database Unavailable**: Return temporary system error
- **API Rate Limits**: Queue request and return estimated wait time
- **Network Failures**: Implement retry mechanism with exponential backoff

## Performance Requirements

### Response Times
- **Save Configuration**: < 2 seconds for standard watchlist (< 50 stocks)
- **Load Configuration**: < 500ms for cached data access
- **Ticker Validation**: < 30 seconds for full watchlist validation

### Scalability Considerations
- **Concurrent Users**: Support multiple users without data corruption
- **Large Watchlists**: Handle configurable limits gracefully
- **API Rate Limits**: Intelligent queuing to maximize throughput

### Caching Strategy
- **Ticker Validations**: 24-hour cache to minimize API usage
- **Configuration Data**: Memory cache for current user session
- **API Responses**: Smart caching with TTL based on data freshness

## Testing Requirements

### Unit Testing
- Input validation with edge cases (empty, oversized, invalid formats)
- Encryption/decryption with various data scenarios
- Error handling for all failure conditions
- Mock external API responses for validation testing

### Integration Testing  
- End-to-end configuration save and load cycles
- External API integration with rate limiting
- Database encryption and query performance
- Cross-platform compatibility (iOS/Android)

### Security Testing
- Attempt unauthorized configuration access
- Verify encryption strength and key management
- Test session validation and expiration handling
- Audit trail completeness and integrity