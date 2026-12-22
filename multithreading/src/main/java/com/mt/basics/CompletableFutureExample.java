package com.mt.basics;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CompletableFutureExample {

    static void main() {
//        CompletableFuture<String> cf = new CompletableFuture<>();
//        cf.completeAsync(CompletableFutureExample::work)
//                .thenAcceptAsync(s -> {
//                    System.out.println(Thread.currentThread().getName());
//                    System.out.println(s + "1");
//                }).join();
//        cf.thenApply(String::length).thenAccept(System.out::println);
//        cf.thenApply(s -> CompletableFuture.supplyAsync(s::length)).thenAccept(c -> c.thenAccept(System.out::println));
//        cf.thenCompose(s -> CompletableFuture.supplyAsync(() -> s)).thenAccept(System.out::println);

//        try(ExecutorService executorService = Executors.newFixedThreadPool(4))
//        {
//            CompletableFuture.supplyAsync(CompletableFutureExample::work, executorService)
//                    .acceptEither(CompletableFuture.supplyAsync(() -> {
//                        try {
//                            System.out.println(Thread.currentThread().getName());
//                            Thread.sleep(200);
//                        } catch (InterruptedException e) {
//                            throw new RuntimeException(e);
//                        }
//                        return "2nd work";
//                    }, executorService), s -> {
//                        System.out.println(Thread.currentThread().getName());
//                        System.out.println(s);
//                    }).join();
//        }

        try(ExecutorService executorService = Executors.newFixedThreadPool(3))
        {
            CompletableFuture.supplyAsync(CompletableFutureExample::work, executorService)
                    .acceptEitherAsync(CompletableFuture.supplyAsync(() -> {
                        try {
                            Thread.sleep(2000);
                            System.out.println(Thread.currentThread().getName());
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        return "2nd work";
                    }, executorService), s -> {
                        System.out.println(Thread.currentThread().getName());
                        System.out.println(s);
                    }, executorService).join();
        }
    }

    static String work() {
        try {
            Thread.sleep(1000);
            System.out.println(Thread.currentThread().getName());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "1st work";
    }

}
