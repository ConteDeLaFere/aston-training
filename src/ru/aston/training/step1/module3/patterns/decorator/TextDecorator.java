package ru.aston.training.step1.module3.patterns.decorator;

public abstract class TextDecorator implements Text {

    protected Text decorator;

    public TextDecorator(Text decorator) {
        this.decorator = decorator;
    }

    @Override
    public void print(String text) {
        decorator.print(text);
    }
}
