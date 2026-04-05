package ru.aston.training.step1.module3.patterns.responsibilitychain;

public abstract class Resistance {

    protected Resistance next;

    public void setNext(Resistance next) {
        this.next = next;
    }

    public abstract void processDamage(int damage);
}
