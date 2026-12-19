package com.mt.real.world.concurrency;

import org.graalvm.nativeimage.Platform;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class Restuarant {

    static void main() throws InterruptedException {
        // Sequential
//        Thread.currentThread().setName("Cook1");
//        cookDish1();
//        cookDish2();

        // Cooking synchronously
//        Thread thread1 = new Thread(() -> cookDish1());
//        thread1.setName("Cook1");
//        Thread thread2 = new Thread(() -> cookDish2());
//        thread2.setName("Cook2");
//
//        thread1.start();
//        thread2.start();
//
//        thread1.join();
//        thread2.join();

//        Thread t1 = Thread.ofPlatform().name("Cook1").start(() -> cookDish1());
//        Thread t2 = Thread.ofPlatform().name("Cook2").start(() -> cookDish2());
//
//        t1.join();
//        t2.join();

//        Thread.ofVirtual().name("Cook1").start(() -> cookDish1()).join();
//        Thread.ofVirtual().name("Cook2").start(() -> cookDish2()).join();

        //ThreadFactory
//        ThreadFactory tf = Thread.ofVirtual().name("VT-", 10).factory();
//        Thread t1 = tf.newThread(Restuarant::cookDish1);
//        Thread t2 = tf.newThread(Restuarant::cookDish1);
//        t1.start();
//        t1.join();
//        t2.start();
//        t2.join();

        ThreadFactory tf = Thread.ofPlatform().name("PT-", 20).factory();
        try(ExecutorService es = Executors.newFixedThreadPool(2, tf))
        {
            es.submit(Restuarant::cookDish1);
            es.submit(Restuarant::cookDish2);
        }

        IO.println("Finsihed cooking");
    }

    public static void cookDish1() {
        IO.println(Thread.currentThread().getName() + " is cooking dish 1");
    }

    public static void cookDish2() {
        IO.println(Thread.currentThread().getName() + " is cooking dish 2");
    }
}
