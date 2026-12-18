package com.sspdev.patterns.behavioral.mediator;

/**
 * Реализация паттерна "Посредник" (Mediator).
 * Суть примера — участники чата ({@link ChatUser}) не хранят прямых ссылок друг на друга
 * и не рассылают сообщения сами, а общаются только через центральный объект-посредник
 * ({@link ChatRoom}). Когда один пользователь отправляет текст через {@link ChatUser#sendMessage(String)},
 * чат перехватывает его и доставляет всем остальным участникам списка.
 */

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