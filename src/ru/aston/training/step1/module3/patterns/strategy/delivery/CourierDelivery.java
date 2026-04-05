package ru.aston.training.step1.module3.patterns.strategy.delivery;

public class CourierDelivery implements DeliveryStrategy {

    @Override
    public double calculateCost(double weight) {
        return 500 + 20  * weight;
    }
}
