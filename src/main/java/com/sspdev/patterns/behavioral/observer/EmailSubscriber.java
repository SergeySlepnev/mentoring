package com.sspdev.patterns.behavioral.observer;

public class EmailSubscriber implements Subscriber {

    private final String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String news) {
        System.out.println("Sending email on " + email + ": " + news);
    }
}