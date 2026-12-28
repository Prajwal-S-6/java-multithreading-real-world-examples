package com.mt.basics;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CountDownLatchExample {
    static CountDownLatch countDownLatch = new CountDownLatch(3);

    static void main() throws InterruptedException {
        try(ExecutorService executorService = Executors.newFixedThreadPool(3))
        {
            executorService.submit(CountDownLatchExample::startService1);
            executorService.submit(CountDownLatchExample::startService2);
            executorService.submit(CountDownLatchExample::startService3);

            countDownLatch.await();
            System.out.println("All service started. Now continuing the work...");
        }
    }

    public static void startService1()
    {
        try {
            Thread.sleep(1000);
            System.out.println("Service 1 started");
        } catch (Exception e)
        {
            System.out.println("Interrupted");
        }
        finally {
            countDownLatch.countDown();
        }
    }

    public static void startService2()
    {
        System.out.println("Service 2 started");
        countDownLatch.countDown();
    }

    public static void startService3()
    {
        System.out.println("Service 3 started");
        countDownLatch.countDown();
    }

}
