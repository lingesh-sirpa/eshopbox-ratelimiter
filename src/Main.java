import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Enter requests per second: ");
            int limit = scanner.nextInt();

            System.out.print("Enter number of requests: ");
            int totalRequests = scanner.nextInt();

            // Create RateLimiter object
            RateLimiter limiter = new RateLimiter(limit);

            System.out.println("\n--- Request Results ---");

            // Process requests
            for (int i = 1; i <= totalRequests; i++) {

                boolean allowed = limiter.allowRequest();

                if (allowed) {
                    System.out.println(
                            "Request " + i + " : Allowed"
                    );
                } else {
                    System.out.println(
                            "Request " + i + " : Rejected"
                    );
                }
            }

        } catch (IllegalArgumentException e) {

            System.out.println("Error: " + e.getMessage());

        } catch (java.util.InputMismatchException e) {

            System.out.println(
                    "Error: Please enter valid integer values."
            );

        } finally {
            scanner.close();
        }

    }
}
