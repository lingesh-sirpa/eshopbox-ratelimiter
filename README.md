# Rate Limiter

## Overview
A Java-based rate limiter that allows a maximum of **N requests per second**. It uses synchronization to handle multiple threads safely.

## Technologies Used
- Java 21
- Multithreading
- Synchronization
- Java Concurrency Utilities

## How It Works
- The rate limit (`N`) is configurable through the constructor.
- The limiter tracks the current second and the number of allowed requests.
- It allows requests until the configured limit is reached.
- Additional requests within the same second are rejected.
- The counter resets when a new second begins.

## Thread Safety
The `allowRequest()` method uses the `synchronized` keyword.
This ensures that only one thread at a time can check the request count, reset the counter, and update it. This prevents race conditions when multiple threads access the same limiter instance.

## Testing
The implementation was tested with:
- Sequential requests.
- Multiple concurrent threads.
- Different rate limits.
- Zero and negative limit validation.
- Counter reset when the second changes.

A concurrent test using 100 threads and a fixed clock verified that the number of allowed requests never exceeded the configured limit.

## Assumptions and Limitations
- Uses a fixed-window approach based on clock seconds.
- All threads must share the same `RateLimiter` instance.
- Thread safety is guaranteed within a single JVM.
- It does not coordinate requests across multiple application instances.
- Requests near a second boundary may result in up to `2N` requests within a rolling one-second period.

## Conclusion
The implementation provides a simple, configurable, and thread-safe rate limiter that restricts requests per second using Java synchronization.
