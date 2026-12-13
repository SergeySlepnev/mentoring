package com.sspdev.patterns.behavioral.strategy;

public class SbpPayment implements PaymentStrategy {

    private final String phoneNumber;

    public SbpPayment(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void pay(int amount) {
        System.out.println("Payment " + amount + " by SBP via " + phoneNumber);
    }
}