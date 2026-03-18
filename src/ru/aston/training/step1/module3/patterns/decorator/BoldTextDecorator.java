package ru.aston.training.step1.module3.patterns.decorator;

public class BoldTextDecorator extends TextDecorator {

    public BoldTextDecorator(Text decorator) {
        super(decorator);
    }

    @Override
    public void print(String text) {
        super.print(text);
        System.out.println("Applying BOLD style...");
    }
}
