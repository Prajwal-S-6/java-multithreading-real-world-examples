package com.mt.basics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ConditionExample {
    static Lock lock = new ReentrantLock();
    static Condition producerCondition = lock.newCondition();
    static Condition consumerCondition = lock.newCondition();
    static List<Integer> list = new ArrayList();
    static boolean isDone = false;

    static void main() throws InterruptedException {
        Thread.ofPlatform().start(ConditionExample::producer);
        Thread.ofPlatform().start(ConditionExample::consumer);
    }

    static void producer(){
        try {
            lock.lock();
            for (int i = 1; i < 10; i++) {
                while (list.size() >= 3) {
                    producerCondition.await();
                }
                list.add(i);
                consumerCondition.signal();
            }
            isDone = true;
            consumerCondition.signal();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

    static void consumer(){
        try {
            lock.lock();
            while(!isDone || !list.isEmpty()) {
                while(list.isEmpty() && !isDone) {
                    producerCondition.signal();
                    consumerCondition.await();
                }
                if(!list.isEmpty()) {
                    System.out.println(list.removeLast());
                    producerCondition.signal();
                }
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            lock.unlock();
        }
    }

}
