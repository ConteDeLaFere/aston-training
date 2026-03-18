package ru.aston.training.step1.module3.patterns.decorator;

public class UnderlineTextDecorator extends TextDecorator {

    public UnderlineTextDecorator(Text decorator) {
        super(decorator);
    }

    @Override
    public void print(String text) {
        super.print(text);
        System.out.println("Applying UNDERLINE style...");
    }
}
