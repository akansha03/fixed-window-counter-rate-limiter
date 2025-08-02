# FixedWindowCounterRateLimiter

A Java-based implementation of the Fixed Window Counter algorithm for rate limiting in backend systems. This project provides a thread-safe solution to prevent users from exceeding a fixed number of API requests within a specified time window.

## 🎯 Project Overview

The FixedWindowCounterRateLimiter implements a simple yet effective rate limiting mechanism using the Fixed Window Counter algorithm. It tracks API requests per user and endpoint, ensuring that users cannot exceed predefined limits (e.g., 100 requests per minute).

## ✨ Key Features

- **Simple Implementation**: Clean and straightforward fixed window rate limiting logic
- **Thread-Safe**: Uses `ConcurrentHashMap` for thread-safe operations in multi-threaded environments
- **Configurable Limits**: Customizable request limits and time windows per endpoint
- **User-Specific Tracking**: Separate rate limiting per user and endpoint combination
- **Extensible Design**: Easy to extend for distributed environments (Redis integration)
- **Learning Resource**: Ideal for understanding system design concepts and rate limiting patterns

## 🛠️ Tech Stack

- **Java 21** - Core programming language
- **Maven** - Build tool and dependency management
- **ConcurrentHashMap** - Thread-safe data structures
- **JUnit** - Unit testing framework (test structure in place)

## 🚀 Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6+

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd RateLimiter
```

2. Build the project:
```bash
mvn clean compile
```

3. Run tests:
```bash
mvn test
```

## 📖 Usage

### Basic Usage

```java
import com.rateLimiter.classes.FixedWindowCounter;
import com.rateLimiter.classes.RateLimitConfig;
import java.time.Duration;

// Create rate limiter instance
FixedWindowCounter rateLimiter = new FixedWindowCounter();

// Configure rate limits for an endpoint
RateLimitConfig config = new RateLimitConfig(100L, Duration.ofMinutes(1));
rateLimiter.updateLimits("/api/users", config);

// Check if request is allowed
String userId = "user123";
String endpoint = "/api/users";

if (rateLimiter.allowRequests(userId, endpoint)) {
    // Process the request
    System.out.println("Request allowed");
} else {
    // Reject the request
    System.out.println("Rate limit exceeded");
}

// Get current status
RateLimitStatus status = rateLimiter.getStatus(userId, endpoint);
System.out.println("Used: " + status.consumedLimit + "/" + status.maxRateLimit);
```

### Configuration Options

- **MAX_COUNTER**: Maximum number of requests allowed in the time window
- **windowTime**: Duration of the time window (e.g., 1 minute, 1 hour)
- **User-specific limits**: Different limits can be set per user and endpoint combination

## 🔧 How the Fixed Window Algorithm Works

The Fixed Window Counter algorithm works as follows:

1. **Time Window Division**: Time is divided into fixed windows (e.g., 1-minute intervals)
2. **Request Counting**: Each request increments a counter for the current window
3. **Limit Enforcement**: If the counter exceeds the limit, requests are rejected
4. **Window Reset**: When a new time window starts, the counter resets to zero

### Example Timeline:
```
Window 1 (00:00-00:01): 95 requests → Allowed
Window 2 (00:01-00:02): 105 requests → 100 allowed, 5 rejected
Window 3 (00:02-00:03): 0 requests → Counter resets
```

## ⚠️ Performance Considerations

### Trade-offs

**Pros:**
- Simple to implement and understand
- Low memory overhead
- Fast request processing

**Cons:**
- **Boundary Problem**: Users can make many requests at window boundaries
- **Memory Usage**: In-memory storage limits scalability
- **No Sliding Window**: Less precise than sliding window algorithms

### Boundary Problem Example:
```
Window 1: 100 requests at 00:00:59
Window 2: 100 requests at 00:01:00
Total: 200 requests in 2 seconds!
```

## 🔮 Future Enhancements

### Suggested Improvements

1. **Sliding Window Counter**: Implement sliding window for more precise rate limiting
2. **Redis Integration**: Move to distributed storage for multi-instance deployments
3. **Async Bucket Refill**: Implement token bucket algorithm for smoother rate limiting
4. **Spring Boot Integration**: Add Spring Boot starter for easy integration
5. **Metrics & Monitoring**: Add Prometheus metrics and health checks
6. **Configuration Management**: Support for external configuration files

### Redis Implementation Example:
```java
// Future enhancement - Redis-based rate limiter
public class RedisFixedWindowCounter implements RateLimiter {
    // Use Redis INCR and EXPIRE commands
    // Supports distributed environments
}
```

## 🧪 Testing

Run the test suite to verify the implementation:

```bash
mvn test
```

The project includes unit tests for the core rate limiting functionality.

## 📁 Project Structure

```
src/
├── main/java/com/rateLimiter/
│   ├── classes/
│   │   ├── FixedWindowCounter.java    # Main implementation
│   │   ├── RateLimitConfig.java       # Configuration class
│   │   ├── RateLimitStatus.java       # Status response
│   │   └── RequestWindow.java         # Window tracking
│   └── impl/
│       └── RateLimiter.java           # Interface definition
└── test/java/com/rateLimiter/
    └── FixedWindowCounterTests.java   # Unit tests
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- Inspired by system design concepts and rate limiting patterns
- Built for learning and practical application in backend services 