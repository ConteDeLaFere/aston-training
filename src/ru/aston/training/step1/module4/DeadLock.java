package ru.aston.training.step1.module4;


public class DeadLock {
    private final Object lock1 = new Object();
    private final Object lock2 = new Object();

    public void method1() {
        synchronized (lock1) {
            System.out.println("Thread 1: заблокировал lock1");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            synchronized (lock2) {
                System.out.println("Thread 1: заблокировал lock2");
            }
        }
    }

    public void method2() {
        synchronized (lock2) {
            System.out.println("Thread 2: заблокировал lock2");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            synchronized (lock1) {
                System.out.println("Thread 2: заблокировал lock1");
            }
        }
    }

    public static void main(String[] args) {
        DeadLock dl = new DeadLock();
        new Thread(dl::method1).start();
        new Thread(dl::method2).start();
    }
}
