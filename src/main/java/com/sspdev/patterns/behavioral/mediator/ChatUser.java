package com.sspdev.patterns.behavioral.mediator;

public class ChatUser extends User {

    protected ChatUser(ChatMediator chatMediator, String name) {
        super(chatMediator, name);
    }

    @Override
    public void sendMessage(String message) {
        System.out.println(name + " send message: " + message);
        chatMediator.sengMessage(message, this);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(name + " received message: " + message);
    }
}