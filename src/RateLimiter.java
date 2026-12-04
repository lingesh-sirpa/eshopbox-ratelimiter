import java.util.function.LongSupplier;

public class RateLimiter {

    private final int limit;
    private long currentSecond = -1;
    private int requestCount = 0;
    private final LongSupplier clock;

    public RateLimiter(int limit) {
        this(limit, System::currentTimeMillis);
    }

    RateLimiter(int limit, LongSupplier clock) {

        if (limit <= 0) {
            throw new IllegalArgumentException(
                    "Limit must be greater than zero"
            );
        }

        this.limit = limit;
        this.clock = clock;
    }

    public synchronized boolean allowRequest(){

        long second = System.currentTimeMillis() / 1000;

        if(second != currentSecond){
            currentSecond = second;
            requestCount = 0;
        }
        if(requestCount >= limit){
            return false;
        }

        requestCount++;

        return true;
    }
}
