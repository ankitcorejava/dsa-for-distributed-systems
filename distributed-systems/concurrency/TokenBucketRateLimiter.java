package concurrency;
import java.util.concurrent.atomic.AtomicLong;

public class TokenBucketRateLimiter {

    private final long capacity;
    private final long refillRatePerSecond;
    private final AtomicLong availableTokens;
    private volatile long lastRefillTimestamp;

    public TokenBucketRateLimiter(long capacity, long refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
        this.availableTokens = new AtomicLong(capacity);
        this.lastRefillTimestamp = System.nanoTime();
    }

    public synchronized boolean allowRequest() {
        refill();

        if (availableTokens.get() > 0) {
            availableTokens.decrementAndGet();
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.nanoTime();
        long elapsedSeconds = (now - lastRefillTimestamp) / 1_000_000_000;

        if (elapsedSeconds > 0) {
            long tokensToAdd = elapsedSeconds * refillRatePerSecond;
            long newTokenCount = Math.min(capacity, availableTokens.get() + tokensToAdd);
            availableTokens.set(newTokenCount);
            lastRefillTimestamp = now;
        }
    }

    // Demo
    public static void main(String[] args) throws InterruptedException {
        TokenBucketRateLimiter limiter = new TokenBucketRateLimiter(5, 1);

        for (int i = 1; i <= 10; i++) {
            System.out.println("Request " + i + " allowed: " + limiter.allowRequest());
            Thread.sleep(300);
        }
    }
}
