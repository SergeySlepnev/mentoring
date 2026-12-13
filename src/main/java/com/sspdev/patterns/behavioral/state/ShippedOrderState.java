package com.sspdev.patterns.behavioral.state;

public class ShippedOrderState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Error. The order was paid and shipped!");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error. The order was already shipped!");
    }
}