package ru.aston.training.step1.module3.patterns.decorator;

public class ItalicTextDecorator extends TextDecorator {

    public ItalicTextDecorator(Text textDecorator) {
        super(textDecorator);
    }

    @Override
    public void print(String text) {
        super.print(text);
        System.out.println("Applying ITALIC style...");
    }
}
