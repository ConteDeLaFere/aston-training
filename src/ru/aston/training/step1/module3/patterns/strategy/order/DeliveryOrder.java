package ru.aston.training.step1.module3.patterns.strategy.order;

import ru.aston.training.step1.module3.patterns.strategy.delivery.DeliveryStrategy;

public class DeliveryOrder {

    private double weight;
    private DeliveryStrategy strategy;

    public DeliveryOrder(double weight, DeliveryStrategy strategy) {
        this.weight = weight;
        this.strategy = strategy;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setStrategy(DeliveryStrategy strategy) {
        this.strategy = strategy;
    }

    public double getWeight() {
        return weight;
    }

    public double calculateCost() {
        return strategy.calculateCost(weight);
    }
}
