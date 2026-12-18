package com.sspdev.patterns.behavioral.strategy;

/**
 * Реализация паттерна "Стратегия" (Strategy).
 * Суть паттерна — реализация разных алгоритмов оплаты ({@link CreditCardPayment}, {@link SbpPayment})
 * под общим интерфейсом {@link PaymentStrategy}. Корзина ({@link ShippingCart})
 * не зависит от деталей конкретного способа оплаты, позволяет переключать их
 * через {@link ShippingCart#setStrategy(PaymentStrategy)} и делегирует проведение платежа
 * выбранной стратегии в методе {@link ShippingCart#checkout(int)}.
 */

public class StrategyRunner {

    public static void main(String[] args) {
        var shippingCart = new ShippingCart();
        shippingCart.setStrategy(new CreditCardPayment("184855447"));
        shippingCart.checkout(2500);
    }
}