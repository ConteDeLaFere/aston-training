package ru.aston.training.step1.module4;

public class Task {

    private Turn number = Turn.ONE;

    public synchronized void printOne() {
        while (number != Turn.ONE) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.print("1");
        number = Turn.TWO;
        notifyAll();
    }

    public synchronized void printTwo() {
        while (number != Turn.TWO) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.print("2");
        number = Turn.ONE;
        notifyAll();
    }

}
