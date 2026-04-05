package ru.aston.training.step1.module3.patterns.decorator;

public class SimpleText implements Text {

    @Override
    public void print(String text) {
        System.out.println(text);
    }
}
