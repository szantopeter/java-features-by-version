package java_25;

public class JEP444VirtualThreadsExample {
    public static void main(String[] args) throws InterruptedException {
        int numThreads = 1000;
        Runnable task = () -> {
            // Simulate some work
            for (int i = 0; i < 1000; i++) {
                var _ = Math.sqrt(i);
            }
        };

        measurePlatformThreads(numThreads, task);
        measureVirtualThreads(numThreads, task);
    }

    private static void measurePlatformThreads(int numThreads, Runnable task) throws InterruptedException {
        Thread[] platformThreads = new Thread[numThreads];
        long startPlatform = System.nanoTime();
        for (int i = 0; i < numThreads; i++) {
            platformThreads[i] = new Thread(task);
            platformThreads[i].start();
        }
        for (Thread t : platformThreads) {
            t.join();
        }
        long endPlatform = System.nanoTime();
        System.out.printf("Platform threads: %d ms%n", (endPlatform - startPlatform) / 1_000_000);
    }

    private static void measureVirtualThreads(int numThreads, Runnable task) throws InterruptedException {
        Thread[] virtualThreads = new Thread[numThreads];
        long startVirtual = System.nanoTime();
        for (int i = 0; i < numThreads; i++) {
            virtualThreads[i] = Thread.startVirtualThread(task);
        }
        for (Thread t : virtualThreads) {
            t.join();
        }
        long endVirtual = System.nanoTime();
        System.out.printf("Virtual threads: %d ms%n", (endVirtual - startVirtual) / 1_000_000);
    }
}
