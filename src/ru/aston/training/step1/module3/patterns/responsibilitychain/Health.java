package ru.aston.training.step1.module3.patterns.responsibilitychain;

public class Health extends Resistance {

    private int hp = 100;
    public void processDamage(int damage) {
        hp -= damage;
        System.out.println("Damage has been taken. Health remains: " + hp);
    }
}
