package com.sspdev.patterns.behavioral.observer;

/**
 * Реализация паттерна "Наблюдатель" (Observer).
 * Суть примера — моделирование работы новостного канала ({@link NewsChannel}), который оповещает
 * своих подписчиков ({@link Subscriber}) о выходе свежих новостей.
 */

public class ObserverRunner {

    public static void main(String[] args) {
        var newsChannel = new NewsChannel();

        Subscriber mobileAppSubscriber = new MobileAppSubscriber("MobileUser");
        Subscriber emailSubscriber = new EmailSubscriber("Test@gmail.com");

        newsChannel.subscribe(mobileAppSubscriber);
        newsChannel.subscribe(emailSubscriber);

        newsChannel.publishNews("Very interesting news!");

        newsChannel.unsubscribe(emailSubscriber);
        newsChannel.publishNews("Everything is very good!");
    }
}