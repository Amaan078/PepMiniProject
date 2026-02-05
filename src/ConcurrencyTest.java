package com.miniproject.db;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ConcurrencyTest {
    public static void main(String[] args) throws InterruptedException {
        ThreadSafeDB db = new ThreadSafeDB();
        int threadCount = 10;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        System.out.println("Starting Concurrency Test...");

        Runnable writer = () -> {
            for (int i = 0; i < 100; i++) {
                db.put(i, "Value-" + i, 5000L);
            }
        };

        Runnable reader = () -> {
            for (int i = 0; i < 100; i++) {
                db.get(i);
            }
        };

        for (int i = 0; i < 5; i++) executor.submit(writer);
        for (int i = 0; i < 5; i++) executor.submit(reader);

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Concurrency Test Finished. Final check on key 50:");
        System.out.println("Value: " + db.get(50));
    }
}