# Email Service Contract

**Service**: Email Service  
**Purpose**: Automated report generation and delivery with HTML formatting  
**Security Level**: MEDIUM - Email content with financial data

## Interface Definition

### `generateAndSendReport()`
**Purpose**: Create HTML report from scan results and deliver via email

**Input**:
```typescript
interface EmailReportRequest {
  userId: string;                             // Authenticated user identifier
  scanId: string;                             // Completed scan to report on
  recipientEmail: string;                     // Email address (encrypted in storage)
  scanResults: ScanResults;                   // Analysis results to format
  sessionToken: string;                       // Valid session for authorization
}
```

**Output**:
```typescript
interface EmailReportResponse {
  success: boolean;
  reportId?: string;                          // UUID for generated report
  deliveryInfo?: {
    sentAt: Date;                             // Email delivery timestamp
    messageId: string;                        // SMTP message identifier
    recipientEmail: string;                   // Confirmed delivery address
  };
  error?: {
    code: 'SMTP_ERROR' | 'FORMATTING_ERROR' | 'UNAUTHORIZED' | 'NO_RESULTS';
    message: string;
    retryable: boolean;                       // Whether operation can be retried
  };
}
```

**Business Rules**:
- Always send report even when no stocks qualify (per clarification)
- Include summary statistics regardless of qualifying stock count
- Format financial data with appropriate precision (2-4 decimal places)
- Include scan metadata (timestamp, data sources used)

**SMTP Requirements**:
- Support for TLS/SSL encryption (port 587 or 465)
- SMTP authentication using user-provided credentials
- HTML email format with plain text fallback
- Standard email headers for deliverability

---

### `getReportStatus()`
**Purpose**: Check delivery status of a previously sent report

**Input**:
```typescript
interface ReportStatusRequest {
  reportId: string;                           // Report to check status for
  userId: string;                             // User authorization
  sessionToken: string;                       // Valid session
}
```

**Output**:
```typescript
interface ReportStatusResponse {
  reportId: string;
  status: 'PENDING' | 'SENT' | 'FAILED' | 'RETRY_QUEUED';
  deliveryAttempts: DeliveryAttempt[];
  error?: {
    code: 'REPORT_NOT_FOUND' | 'UNAUTHORIZED';
    message: string;
  };
}

interface DeliveryAttempt {
  attemptNumber: number;                      // Retry attempt count (1-based)
  attemptedAt: Date;                          // When delivery was tried
  status: 'SUCCESS' | 'FAILED' | 'TIMEOUT';
  smtpResponse?: string;                      // Server response message
  errorMessage?: string;                      // Failure reason if applicable
}
```

---

### `retryFailedReport()`
**Purpose**: Retry delivery of a previously failed email report

**Input**:
```typescript
interface ReportRetryRequest {
  reportId: string;                           // Failed report to retry
  userId: string;                             // User authorization
  sessionToken: string;                       // Valid session
  newRecipientEmail?: string;                 // Optional updated email address
}
```

**Output**:
```typescript
interface ReportRetryResponse {
  success: boolean;
  newDeliveryAttempt?: DeliveryAttempt;
  error?: {
    code: 'MAX_RETRIES_EXCEEDED' | 'REPORT_NOT_FOUND' | 'UNAUTHORIZED';
    message: string;
  };
}
```

**Retry Policy**:
- Maximum 3 retry attempts per report
- Exponential backoff: 5 minutes, 15 minutes, 1 hour
- Allow email address changes on retry attempts
- Preserve original report content across retry attempts

## HTML Report Format

### Email Structure
```html
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Weekly Stock Scanner Results</title>
    <style>
        /* Inline CSS for email client compatibility */
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { background-color: #f8f9fa; padding: 15px; border-radius: 5px; }
        .summary { margin: 20px 0; }
        .results-table { width: 100%; border-collapse: collapse; margin: 20px 0; }
        .results-table th, .results-table td { 
            border: 1px solid #ddd; padding: 8px; text-align: left; 
        }
        .results-table th { background-color: #f2f2f2; }
        .buy-signal { color: #28a745; font-weight: bold; }
        .no-results { color: #6c757d; font-style: italic; }
        .footer { margin-top: 30px; font-size: 12px; color: #6c757d; }
    </style>
</head>
<body>
    <!-- Content sections defined below -->
</body>
</html>
```

### Header Section
```typescript
interface ReportHeader {
  title: string;                              // "Weekly Stock Scanner Results"
  scanDate: Date;                             // When analysis was performed
  userDisplayName: string;                    // Recipient user name
  scanDuration: string;                       // Human-readable processing time
}
```

### Summary Statistics
```typescript
interface ReportSummary {
  totalStocksAnalyzed: number;                // Successfully processed count
  qualifyingStocks: number;                   // Stocks meeting buy criteria
  excludedTickers: string[];                  // Invalid symbols skipped
  dataSourcesUsed: string[];                  // APIs utilized for data
  processingDetails: {
    apiCallsUsed: number;                     // Total API requests made
    errorCount: number;                       // Non-fatal errors encountered
    processingDuration: string;               // Human-readable duration
  };
}
```

### Results Table Format
When qualifying stocks found:
| Stock Symbol | Close Price | 200 EMA | MACD Histogram | Buy Signal |
|--------------|-------------|---------|----------------|------------|
| AAPL         | $150.25     | $145.30 | 0.0234         | ✓ BUY      |
| MSFT         | $305.67     | $298.45 | 0.0156         | ✓ BUY      |

When no stocks qualify:
```html
<div class="no-results">
    <p><strong>No stocks in your watchlist met the buy criteria this week.</strong></p>
    <p>Buy Signal Requirements:</p>
    <ul>
        <li>Weekly Close Price > 200-period EMA</li>
        <li>MACD Histogram > 0</li>
    </ul>
    <p>All {{totalAnalyzed}} stocks in your watchlist were analyzed.</p>
</div>
```

### Footer Information
- Scan completion timestamp
- Data source attribution (Alpha Vantage, Yahoo Finance)
- Disclaimer about investment decisions
- Technical analysis methodology summary

## SMTP Configuration

### Supported SMTP Providers
```typescript
interface SMTPConfiguration {
  host: string;                               // SMTP server hostname
  port: number;                               // 587 (TLS) or 465 (SSL)  
  secure: boolean;                            // Use SSL/TLS encryption
  auth: {
    user: string;                             // SMTP username
    pass: string;                             // SMTP password (encrypted)
  };
  from: string;                               // Sender email address
}
```

**Common Provider Settings**:
- **Gmail**: smtp.gmail.com:587 (TLS)
- **Outlook**: smtp-mail.outlook.com:587 (TLS)
- **Yahoo**: smtp.mail.yahoo.com:587 (TLS) 
- **Custom SMTP**: User-configurable host and port

### Security Requirements
- All SMTP credentials encrypted at rest using device keystore
- TLS/SSL required for all email transmission
- No credentials logged in plain text
- SMTP passwords must use app-specific passwords where supported

### Authentication Methods
- **Username/Password**: Standard SMTP AUTH
- **OAuth 2.0**: For supported providers (future enhancement)
- **App Passwords**: Recommended for Gmail, Yahoo
- **API Keys**: For transactional email services (future enhancement)

## Error Handling

### SMTP Delivery Errors
```typescript
interface SMTPError {
  code: number;                               // SMTP response code
  response: string;                           // Server error message
  category: 'AUTH' | 'NETWORK' | 'RECIPIENT' | 'CONTENT' | 'QUOTA';
}
```

**Common Error Categories**:
- **Authentication (535)**: Invalid SMTP credentials
- **Network (421, 451)**: Temporary server issues, retry appropriate
- **Recipient (550, 551)**: Invalid email address, permanent failure
- **Content (552, 554)**: Message rejected by spam filters
- **Quota (552)**: Mailbox full or size limits exceeded

### Retry Logic
- **Temporary Errors**: Retry with exponential backoff
- **Permanent Errors**: Do not retry, report failure to user
- **Authentication Errors**: Require user to update SMTP credentials
- **Network Timeouts**: Retry up to 3 times with increasing delays

### User Error Communication
- **Generic Messages**: Avoid exposing technical SMTP details
- **Actionable Guidance**: Suggest credential updates or email verification
- **Status Tracking**: Provide delivery confirmation when successful
- **Troubleshooting**: Link to common email setup issues

## Performance Requirements

### Response Times
- **Report Generation**: < 5 seconds for typical scan results
- **Email Delivery**: < 30 seconds for successful SMTP transmission  
- **Status Queries**: < 1 second for report status lookups
- **Retry Operations**: < 2 seconds to initiate retry attempt

### Content Size Limits
- **HTML Report**: < 100KB including inline CSS and formatting
- **Attachment Support**: Not implemented in initial version
- **Image Embedding**: No external images, inline CSS only
- **Email Size**: Target < 250KB total message size

### Scalability Considerations
- **Concurrent Reports**: Support multiple users sending reports simultaneously
- **SMTP Connection Pooling**: Reuse connections for better performance
- **Template Caching**: Cache HTML templates for faster generation
- **Delivery Queue**: Queue reports if SMTP server temporarily unavailable

## Testing Strategy

### Unit Testing
- **HTML Generation**: Verify correct formatting with various result sets
- **Template Processing**: Test with edge cases (empty results, large datasets)
- **Error Handling**: Mock SMTP failures and verify error categorization
- **Content Validation**: Ensure proper escaping and formatting

### Integration Testing
- **SMTP Delivery**: Test with real email providers (Gmail, Outlook)
- **End-to-End Flow**: Generate and deliver reports from actual scan results
- **Error Recovery**: Test retry logic with simulated network failures
- **Cross-Platform**: Verify consistent behavior on iOS and Android

### Security Testing
- **Credential Protection**: Verify SMTP passwords properly encrypted
- **Email Content**: Ensure no sensitive data leakage in headers or content
- **TLS Validation**: Confirm encrypted transmission for all providers
- **Authentication**: Test various SMTP authentication methods

### User Experience Testing
- **Email Client Compatibility**: Test HTML rendering across major clients
- **Mobile Responsiveness**: Verify report readability on mobile email apps
- **Accessibility**: Ensure screen reader compatibility
- **Spam Filter Avoidance**: Test deliverability to major email providers