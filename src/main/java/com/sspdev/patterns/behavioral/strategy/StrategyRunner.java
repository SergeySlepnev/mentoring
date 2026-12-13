package com.sspdev.patterns.behavioral.strategy;

public class StrategyRunner {

    public static void main(String[] args) {
        var shippingCart = new ShippingCart();
        shippingCart.setStrategy(new CreditCardPayment("184855447"));
        shippingCart.checkout(2500);
    }
}