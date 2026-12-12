package com.sspdev.patterns.behavioral.mediator;

public abstract class User {

    protected final ChatMediator chatMediator;
    protected final String name;

    protected User(ChatMediator chatMediator, String name) {
        this.chatMediator = chatMediator;
        this.name = name;
    }

    public abstract void sendMessage(String message);
    public abstract void receiveMessage(String message);
}