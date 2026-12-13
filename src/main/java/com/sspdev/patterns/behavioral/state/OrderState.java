package com.sspdev.patterns.behavioral.state;

public interface OrderState {

    void pay(Order order);
    void ship(Order order);
}