package com.sspdev.patterns.behavioral.observer;

public class MobileAppSubscriber implements Subscriber {

    private final String username;

    public MobileAppSubscriber(String username) {
        this.username = username;
    }

    @Override
    public void update(String news) {
        System.out.println("New push notification for " + username + ": " + news);
    }
}