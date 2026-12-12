package com.sspdev.patterns.behavioral.mediator;

public interface ChatMediator {

    void sengMessage(String message, User sender);

    void addUser(User user);
}