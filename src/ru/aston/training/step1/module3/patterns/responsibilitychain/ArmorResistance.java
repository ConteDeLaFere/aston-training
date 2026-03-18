package ru.aston.training.step1.module3.patterns.responsibilitychain;

public class ArmorResistance extends Resistance {

    public void processDamage(int damage) {
        int reduced = (int) (damage * 0.75);
        System.out.println("Armor reduced damage by: " + reduced);

        if (reduced > 0 && next != null) next.processDamage(reduced);
    }
}
