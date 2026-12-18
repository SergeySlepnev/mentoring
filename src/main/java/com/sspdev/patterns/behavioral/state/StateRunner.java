package com.sspdev.patterns.behavioral.state;

/**
 * Реализация паттерна "Состояние" (State).
 * Суть примера — управление жизненным циклом заказа ({@link Order}), поведение которого
 * при вызове методов {@link Order#pay()} и {@link Order#ship()} меняется в зависимости от
 * его текущего статуса ({@link NewOrderState}, {@link PaidOrderState}, {@link ShippedOrderState}).
 */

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