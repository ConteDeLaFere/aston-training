package ru.aston.training.step1.module4;

public class TestTask {

    public static void main() {

        Task task = new Task();
        Thread t1 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                task.printOne();
            }
        });
        Thread t2 = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                task.printTwo();
            }
        });

        t1.start();
        t2.start();
    }
}
