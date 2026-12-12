package com.sspdev.patterns.behavioral.mediator;

import java.util.ArrayList;
import java.util.List;

public class ChatRoom implements ChatMediator {

    private final List<User> chatUsers = new ArrayList<>();


    @Override
    public void sengMessage(String message, User sender) {
        for (User chatUser : chatUsers) {
            if (chatUser != sender) {
                chatUser.receiveMessage(message);
            }
        }
    }

    @Override
    public void addUser(User user) {
        chatUsers.add(user);
    }
}