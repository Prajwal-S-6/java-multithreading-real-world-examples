package com.mt.basics;

public class WaitNotifyExample {

    static void main() throws InterruptedException {
        Example e = new Example();
        Thread t1 = Thread.ofPlatform().start(e::printEven);
        Thread t2 = Thread.ofPlatform().start(e::printOdd);

        t1.join();
        t2.join();
    }

    private static class Example {
        int num = 0;
        synchronized void printEven() {
            try {
                while (true) {
                    while (num %2 != 0 && num < 10) {
                        wait();
                    }
                    if (num > 10) {
                        notifyAll();
                        break;
                    }

                    System.out.println("Even: " + num);
                    num++;
                    notifyAll();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }

        synchronized void printOdd() {
            try {
                while (true) {
                    while (num %2 == 0 && num < 10) {
                        wait();
                    }
                    if (num > 10) {
                        notifyAll();
                        break;
                    }

                    System.out.println("Odd: " + num);
                    num++;
                    notifyAll();
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
