package com.sspdev.patterns.behavioral.state;

public class NewOrderState implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Order successfully paid!");
        order.setState(new PaidOrderState());
    }

    @Override
    public void ship(Order order) {
        System.out.println("Error. You can't ship unpaid order");
    }
}