# DSA for Distributed Systems

This repository focuses on **data structures and algorithms that are commonly used in real-world backend and distributed systems**, not generic interview problems.

---

## 1. Token Bucket Rate Limiter

### Where is this used?
- API Gateways
- Payment systems
- Banking & fintech platforms
- Microservices traffic control
- Protection against abuse & traffic spikes

### Why Token Bucket?
- Allows **bursts** while maintaining average rate
- More flexible than Leaky Bucket
- Widely used in production systems

### How it works
- Tokens are added to the bucket at a fixed rate
- Each request consumes one token
- If no tokens are available, the request is rejected

### Concurrency considerations
- Thread-safe implementation using synchronization
- Atomic counters to avoid race conditions
- Can be extended to distributed setups using Redis

### Time & Space Complexity
- Time: O(1) per request
- Space: O(1)

### Production considerations
- In-memory limiter works per instance
- Distributed rate limiting requires Redis or a centralized store
- Clock drift and token refill accuracy must be considered