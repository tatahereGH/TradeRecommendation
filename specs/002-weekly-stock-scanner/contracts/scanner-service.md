# Scanner Service Contract

**Service**: Scanner Service  
**Purpose**: Asynchronous technical analysis and buy signal detection  
**Security Level**: MEDIUM - Market data processing with rate limiting

## Interface Definition

### `executeScan()`
**Purpose**: Perform weekly technical analysis on user's watchlist with progress tracking

**Input**:
```typescript
interface ScanExecutionRequest {
  userId: string;                             // Authenticated user identifier
  configurationId: string;                    // Configuration to use for scan
  sessionToken: string;                       // Valid session for authorization
  progressCallback?: (progress: ScanProgress) => void; // Optional progress updates
}
```

**Output**:
```typescript
interface ScanExecutionResponse {
  scanId: string;                             // Unique identifier for this scan
  status: 'STARTED' | 'QUEUED' | 'ERROR';    
  estimatedDuration?: number;                 // Estimated seconds to completion
  error?: {
    code: 'UNAUTHORIZED' | 'INVALID_CONFIG' | 'SYSTEM_ERROR' | 'SCAN_IN_PROGRESS';
    message: string;
  };
}

interface ScanProgress {
  scanId: string;                             // Scan identifier
  phase: 'VALIDATING' | 'FETCHING' | 'CALCULATING' | 'GENERATING_REPORT' | 'COMPLETED';
  tickersProcessed: number;                   // Number of stocks analyzed so far  
  totalTickers: number;                       // Total stocks to analyze
  currentTicker?: string;                     // Currently processing symbol
  percentComplete: number;                    // 0-100 completion percentage
  qualifyingStocks: number;                   // Count meeting buy criteria so far
  estimatedTimeRemaining: number;             // Seconds until completion
  errors: ScanError[];                        // Non-fatal errors encountered
}

interface ScanError {
  ticker: string;                             // Symbol that caused error
  errorType: 'API_ERROR' | 'INVALID_DATA' | 'RATE_LIMITED' | 'CALCULATION_ERROR';
  message: string;                            // Error description
  retryable: boolean;                         // Whether error can be retried
}
```

**Business Rules**:
- Only one active scan per user at a time
- Invalid tickers are silently skipped per clarification requirements
- Progress updates sent every 5 seconds or after each ticker completion
- Scan continues with partial results if some tickers fail

**Rate Limiting**:
- Respect Alpha Vantage rate limits (5 calls/minute, 500/day)
- Implement fallback to Yahoo Finance if rate limits exceeded
- Queue multiple scans if needed, provide estimated start time

---

### `getScanStatus()`
**Purpose**: Check current status of an active or completed scan

**Input**:
```typescript
interface ScanStatusRequest {
  scanId: string;                             // Scan to check status for
  userId: string;                             // User authorization
  sessionToken: string;                       // Valid session
}
```

**Output**:
```typescript
interface ScanStatusResponse {
  scanId: string;
  status: 'QUEUED' | 'RUNNING' | 'COMPLETED' | 'FAILED' | 'CANCELLED';
  progress?: ScanProgress;                    // Current progress if running
  results?: ScanResults;                      // Final results if completed
  error?: {
    code: 'SCAN_NOT_FOUND' | 'UNAUTHORIZED' | 'SYSTEM_ERROR';
    message: string;
  };
}

interface ScanResults {
  scanId: string;
  completedAt: Date;                          // Scan completion timestamp
  totalTickersAnalyzed: number;               // Successfully processed stocks
  qualifyingStocks: StockAnalysis[];          // Stocks meeting buy criteria
  excludedTickers: string[];                  // Invalid symbols that were skipped
  analysisMetadata: {
    dataSource: 'Alpha Vantage' | 'Yahoo Finance' | 'Mixed';
    apiCallsUsed: number;                     // Total API requests made
    processingDuration: number;               // Total seconds to complete
    errorCount: number;                       // Non-fatal errors encountered
  };
}

interface StockAnalysis {
  ticker: string;                             // Stock symbol
  closePrice: number;                         // Weekly closing price
  ema200: number;                             // 200-period EMA value
  macdHistogram: number;                      // MACD histogram value
  buySignal: boolean;                         // Whether stock qualifies
  analysisTimestamp: Date;                    // When calculation was performed
  dataSource: 'Alpha Vantage' | 'Yahoo Finance';
}
```

---

### `cancelScan()`
**Purpose**: Cancel an active scan operation

**Input**:
```typescript
interface CancelScanRequest {
  scanId: string;                             // Scan to cancel
  userId: string;                             // User authorization
  sessionToken: string;                       // Valid session
}
```

**Output**:
```typescript
interface CancelScanResponse {
  success: boolean;
  partialResults?: ScanResults;               // Results up to cancellation point
  error?: {
    code: 'SCAN_NOT_FOUND' | 'ALREADY_COMPLETED' | 'UNAUTHORIZED';
    message: string;  
  };
}
```

**Cancellation Rules**:
- Scan can be cancelled at any time during execution
- Partial results are preserved and returned
- Resources are cleaned up immediately
- No email report sent for cancelled scans

## Technical Analysis Calculations

### 200-Period Exponential Moving Average
```typescript
interface EMACalculation {
  calculateEMA200(prices: number[]): number;
  // Formula: EMA = (Close × 2/(n+1)) + (PreviousEMA × (1 - 2/(n+1)))
  // Where n = 200 periods
}
```

**Requirements**:
- Minimum 200 data points required for accurate calculation
- Use closing prices from weekly timeframe
- Handle missing data points by interpolation or exclusion
- Validate calculation accuracy against known test datasets

### Custom MACD Calculation
```typescript
interface MACDCalculation {
  calculateCustomMACD(prices: number[]): MACDResult;
}

interface MACDResult {
  fastEMA: number;        // 100-period EMA
  slowEMA: number;        // 200-period EMA  
  macdLine: number;       // Fast EMA - Slow EMA
  signalLine: number;     // 50-period EMA of MACD Line
  histogram: number;      // MACD Line - Signal Line
}
```

**Parameters**:
- Fast EMA: 100 periods
- Slow EMA: 200 periods  
- Signal EMA: 50 periods
- All calculations use weekly closing prices

### Buy Signal Logic
```typescript
interface BuySignalEvaluation {
  evaluateBuySignal(analysis: StockAnalysis): boolean;
  // Returns true when (closePrice > ema200) AND (macdHistogram > 0)
}
```

## API Integration

### Alpha Vantage Integration
**Endpoint**: `TIME_SERIES_WEEKLY`
**Rate Limits**: 5 calls/minute, 500 calls/day (free tier)
**Data Format**: JSON with weekly OHLC data

```typescript
interface AlphaVantageRequest {
  function: 'TIME_SERIES_WEEKLY';
  symbol: string;                             // Stock ticker symbol
  apikey: string;                             // API key from secure storage
}

interface AlphaVantageResponse {
  'Meta Data': {
    '1. Information': string;
    '2. Symbol': string;
    '3. Last Refreshed': string;
    '4. Time Zone': string;
  };
  'Weekly Time Series': {
    [date: string]: {
      '1. open': string;
      '2. high': string; 
      '3. low': string;
      '4. close': string;
      '5. volume': string;
    };
  };
}
```

### Yahoo Finance Fallback
**Endpoint**: Public API (unofficial)
**Rate Limits**: Variable, implement conservative throttling
**Use Case**: Fallback when Alpha Vantage unavailable or rate limited

**Error Handling**:
- Implement exponential backoff for rate limit errors
- Automatic failover to Yahoo Finance if Alpha Vantage fails
- Graceful degradation: skip tickers that fail from both sources
- Log all API errors for debugging and rate limit monitoring

## Asynchronous Processing

### Progress Reporting
- **Real-time Updates**: Progress callbacks every 5 seconds minimum
- **Phase Tracking**: Clear indication of current processing phase
- **Error Accumulation**: Collect non-fatal errors without stopping scan
- **Completion Estimation**: Dynamic time estimation based on processing rate

### Concurrent Processing
- **API Rate Limiting**: Serialize API calls to respect rate limits
- **Calculation Parallelization**: Mathematical operations can run in parallel
- **Memory Management**: Stream processing to avoid large object allocation
- **Background Execution**: Scan continues when user navigates away from app

### Resource Management
- **Network Timeouts**: 30-second timeout per API request
- **Memory Limits**: Process watchlists in batches if memory constrained
- **Battery Optimization**: Pause processing if device enters low power mode
- **Cache Utilization**: Reuse recent API data when possible (< 1 hour old)

## Error Handling Strategy

### Recoverable Errors
- **Rate Limits**: Queue requests and retry after cooldown period
- **Network Timeouts**: Exponential backoff retry (max 3 attempts)
- **Invalid Tickers**: Skip silently and continue with remaining symbols
- **Partial API Failures**: Use available data, mark missing data clearly

### Non-Recoverable Errors
- **Authentication Failures**: Stop scan, require re-authentication
- **Configuration Missing**: Stop scan, return configuration error
- **System Resource Exhaustion**: Stop scan, return system error
- **Calculation Errors**: Skip affected ticker, log for investigation

### User Communication
- **Progress Messages**: Clear, non-technical status updates
- **Error Reporting**: Generic messages for users, detailed logs for debugging
- **Completion Notifications**: Summary of results including any issues encountered
- **Retry Guidance**: Clear instructions when user action needed

## Performance Requirements

### Response Times
- **Scan Initiation**: < 2 seconds to start processing
- **Progress Updates**: < 1 second latency for status callbacks
- **Individual Stock Analysis**: < 10 seconds per ticker (including API calls)
- **Results Retrieval**: < 1 second for completed scan results

### Throughput Targets
- **Small Watchlist** (< 20 stocks): Complete in < 5 minutes
- **Medium Watchlist** (20-50 stocks): Complete in < 15 minutes  
- **Large Watchlist** (50+ stocks): Complete within rate limit constraints
- **Concurrent Users**: Support multiple users without degradation

### Scalability Considerations
- **API Rate Management**: Fair queuing for multiple users
- **Memory Usage**: < 100MB per active scan
- **Battery Impact**: Minimize background processing overhead
- **Network Efficiency**: Batch requests where possible

## Testing Strategy

### Unit Testing
- **Calculation Accuracy**: Test EMA and MACD with known datasets
- **Buy Signal Logic**: Verify signal evaluation with edge cases
- **Error Handling**: Mock API failures and verify recovery
- **Progress Tracking**: Validate progress calculation accuracy

### Integration Testing
- **API Integration**: Test with real Alpha Vantage and Yahoo Finance APIs
- **Rate Limit Handling**: Verify proper throttling and fallback behavior
- **End-to-End Flows**: Complete scans with various watchlist sizes
- **Concurrent Scans**: Multiple users scanning simultaneously

### Performance Testing
- **Large Watchlists**: Test with maximum configured ticker counts
- **Network Conditions**: Simulate slow connections and timeouts
- **Memory Usage**: Monitor memory consumption during long scans
- **Battery Impact**: Measure power consumption during background scans

### Security Testing
- **Session Validation**: Verify scan authorization throughout execution
- **API Key Protection**: Ensure no credential leakage in logs or errors
- **Data Encryption**: Verify scan results encrypted in temporary storage
- **Audit Trail**: Confirm all scan activities properly logged