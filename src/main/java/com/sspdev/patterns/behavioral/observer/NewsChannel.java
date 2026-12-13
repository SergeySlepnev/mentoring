package com.sspdev.patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class NewsChannel implements Publisher {

    private final List<Subscriber> subscribers = new ArrayList<>();

    public void publishNews(String news) {
        System.out.println("New news was published: " + news);
        notifySubscribers(news);
    }

    @Override
    public void subscribe(Subscriber subscriber) {
        this.subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(Subscriber subscriber) {
        this.subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscribers(String news) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(news);
        }
    }
}