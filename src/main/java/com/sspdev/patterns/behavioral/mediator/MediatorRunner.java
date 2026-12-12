package com.sspdev.patterns.behavioral.mediator;

public class MediatorRunner {

    public static void main(String[] args) {
        ChatMediator chat = new ChatRoom();

        var jane = new ChatUser(chat, "Jane");
        var alice = new ChatUser(chat, "Alice");
        var john = new ChatUser(chat, "John");


        chat.addUser(jane);
        chat.addUser(alice);
        chat.addUser(john);

        jane.sendMessage("Hello, I am Jane");
        alice.sendMessage("Hello, I am Alice");
        john.sendMessage("Hello, I am John");
    }
}