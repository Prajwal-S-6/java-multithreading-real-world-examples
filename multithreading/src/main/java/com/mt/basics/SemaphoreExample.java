package com.mt.basics;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class SemaphoreExample {

    static Semaphore semaphore = new Semaphore(3);
    static void main() {
        try(ExecutorService executorService = Executors.newFixedThreadPool(5))
        {
            for (int i = 1; i < 6; i++) {
                final int workId = i;
                executorService.submit(() -> work(workId));
            }
        }
    }

    static void work(int workId) {
        try {
            semaphore.acquire();
            Thread.sleep(1000);
            System.out.println(workId + " completed");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            semaphore.release();
        }
    }

}
