import java.util.Scanner;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class RateLimiterTest {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rate limit: ");
        int limit = scanner.nextInt();

        System.out.print("Enter total threads: ");
        int totalThreads = scanner.nextInt();

        if (limit <= 0 || totalThreads <= 0) {
            System.out.println(
                    "Limit and threads must be greater than zero."
            );
            scanner.close();
            return;
        }

        AtomicLong clock = new AtomicLong(1000000);

        RateLimiter limiter =
                new RateLimiter(limit, clock::get);

        ExecutorService executor =
                Executors.newFixedThreadPool(totalThreads);

        CountDownLatch ready =
                new CountDownLatch(totalThreads);

        CountDownLatch start =
                new CountDownLatch(1);

        AtomicInteger allowedCount =
                new AtomicInteger(0);

        for (int i = 0; i < totalThreads; i++) {

            executor.submit(() -> {

                ready.countDown();

                try {
                    start.await();

                    if (limiter.allowRequest()) {
                        allowedCount.incrementAndGet();
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        ready.await();
        start.countDown();

        executor.shutdown();

        boolean completed = executor.awaitTermination(
                10, TimeUnit.SECONDS
        );

        if (!completed) {
            executor.shutdownNow();
            System.out.println("Test timed out.");
        } else {

            System.out.println("\n--- Concurrent Test Results ---");

            System.out.println(
                    "Total Threads: " + totalThreads
            );

            System.out.println(
                    "Allowed Requests: " + allowedCount.get()
            );

            System.out.println(
                    "Rejected Requests: "
                            + (totalThreads - allowedCount.get())
            );

            System.out.println(
                    "Maximum Allowed: " + limit
            );
        }

        scanner.close();
    }
}
