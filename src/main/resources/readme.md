# ApiLimiter

**ApiLimiter** is a Spring Boot backend application that provides **JWT-based authentication** along with **rate limiting** for both authenticated and public APIs. It ensures secure access, prevents API abuse, and provides user/IP-based request throttling.

---

## Overview & Theory

In modern web applications, **rate limiting** is crucial to prevent abuse, avoid server overload, and ensure fair usage of APIs. **ApiLimiter** implements a **centralized RateLimiter filter** that all incoming API requests must pass through.

### How it Works:

1. **JWT Authentication**
    - Secured endpoints require a valid JWT token.
    - `JwtFilter` validates the token and sets the SecurityContext.
    - Public endpoints can be accessed without a token.

2. **Rate Limiting**
    - Every request (authenticated or public) passes through the `RateLimiterFilter`.
    - The filter checks a **threshold** for the requesting entity:
        - Authenticated users → rate limit per user ID
        - Public requests → rate limit per IP address
    - If the threshold is exceeded:
        - HTTP `429 Too Many Requests` is returned
        - Retry information is provided
    - If under threshold → request continues to the intended endpoint

3. **Filter Chain Execution**
    - Filters are executed in order:
        1. `JwtFilter` → populates SecurityContext if JWT is valid
        2. `RateLimiterFilter` → checks request threshold and enforces limits
        3. Controller → actual business logic

---

## Features

- **JWT-secured endpoints**
- **Public APIs with IP-based rate limiting**
- **User-friendly error messages**
    - Invalid JWT → descriptive JSON error
    - Rate limit exceeded → HTTP 429 + retry info
- **Centralized filter-based architecture**
    - Ensures **all requests pass through the RateLimiter filter**
    - Easy to extend or modify thresholds

---




- **Public API Example:** IP-based limit
- **Authenticated API Example:** User-based limit

---

## Advantages

- Prevents **DoS and abuse** of APIs
- Works for **both public and secured endpoints**
- Centralized filter ensures **all APIs are throttled consistently**
- Clear responses for clients on errors or exceeded limits

---

## Next Steps / Improvements

- Upgrade to **Token Bucket Algorithm** for smoother request handling
- Use **Redis** for distributed rate limiting
- Per-endpoint configurable limits
- Add monitoring metrics for API usage

---

