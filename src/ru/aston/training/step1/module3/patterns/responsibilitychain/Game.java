package ru.aston.training.step1.module3.patterns.responsibilitychain;

public class Game {

    public void play() {
        Resistance magicShield = new MagicResistance();
        Resistance armor = new ArmorResistance();
        Resistance health = new Health();

        magicShield.setNext(armor);
        armor.setNext(health);

        magicShield.processDamage(100);
    }
}
