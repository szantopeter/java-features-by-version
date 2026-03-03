package java_21;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.ExecutionException;

public class JEP453StructuredConcurrencyExample {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        System.out.println("Starting Structured Concurrency Example...");
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            // Fork two concurrent tasks using virtual threads
            var fetchUser = scope.fork(() -> fetchUserData());
            var fetchOrders = scope.fork(() -> fetchOrderData());

            // Wait for both tasks to complete (or fail)
            scope.join();
            scope.throwIfFailed();

            // Aggregate results
            String user = fetchUser.get();
            String orders = fetchOrders.get();
            System.out.println("User: " + user);
            System.out.println("Orders: " + orders);
        }
    }

    static String fetchUserData() {
        try { Thread.sleep(500); } catch (InterruptedException ignored) {}
        return "Alice";
    }

    static String fetchOrderData() {
        try { Thread.sleep(700); } catch (InterruptedException ignored) {}
        return "Order#1234";
    }
}
