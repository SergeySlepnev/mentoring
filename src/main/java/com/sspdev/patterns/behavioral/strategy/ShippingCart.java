package com.sspdev.patterns.behavioral.strategy;

public class ShippingCart {

    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout(int totalAmount) {
        if (strategy == null) {
            throw new IllegalArgumentException("Please choose payment strategy");
        }
        strategy.pay(totalAmount);
    }
}