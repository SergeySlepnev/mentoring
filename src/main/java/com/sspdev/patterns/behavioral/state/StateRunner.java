package com.sspdev.patterns.behavioral.state;

public class StateRunner {

    public static void main(String[] args) {
        var order = new Order();

        order.ship();
        order.pay();
        order.pay();
        order.ship();
        order.ship();
    }
}