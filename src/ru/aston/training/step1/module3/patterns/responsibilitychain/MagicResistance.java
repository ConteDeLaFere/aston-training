package ru.aston.training.step1.module3.patterns.responsibilitychain;

public class MagicResistance extends Resistance {

    public void processDamage(int damage) {
        int absorbed = 20;
        int remaining = Math.max(0, damage - absorbed);
        System.out.println("Magic resistance absorbed " + absorbed + ". Remains: " + remaining);

        if (remaining > 0 && next != null) next.processDamage(remaining);
    }
}
