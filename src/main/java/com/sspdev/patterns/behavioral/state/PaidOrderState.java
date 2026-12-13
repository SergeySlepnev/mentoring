package com.sspdev.patterns.behavioral.state;

public class PaidOrderState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Error. The order was already paid");
    }

    @Override
    public void ship(Order order) {
        System.out.println("The order was handed for delivery");
        order.setState(new ShippedOrderState());
    }
}