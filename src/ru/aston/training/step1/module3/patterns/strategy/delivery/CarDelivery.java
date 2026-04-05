package ru.aston.training.step1.module3.patterns.strategy.delivery;

public class CarDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double weight) {
        double standardCost = 1000.0;
        return standardCost + 30 * weight;
    }
}
