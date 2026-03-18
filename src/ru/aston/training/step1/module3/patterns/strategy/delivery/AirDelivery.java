package ru.aston.training.step1.module3.patterns.strategy.delivery;

public class AirDelivery implements DeliveryStrategy {
    @Override
    public double calculateCost(double weight) {
        double standardCost = 2000.0;
        return standardCost + 50 * weight;
    }
}
