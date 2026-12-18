package com.sspdev.patterns.creational.prototype;

import java.util.List;

/**
 * Реализация паттерна "Прототип" (Prototype).
 * Суть примера — создание новых игровых персонажей ({@link GameCharacter}) путём клонирования
 * уже настроенного базового объекта через метод {@link GameCharacter#cloneObject()} (интерфейс {@link Prototype}).
 * Конструктор копирования выполняет глубокое копирование списка инвентаря, благодаря чему
 * изменение предметов у клона (через {@link GameCharacter#addItem(String)}) не затрагивает оригинал.
 */

public class PrototypeRunner {

    public static void main(String[] args) {

        var inventory = List.of("Sword", "Hammer", "Bowl");
        var baseWarrior = new GameCharacter("Base warrior", 100, inventory);

        var firstClone = baseWarrior.cloneObject();
        firstClone.setName("Aragorn");
        firstClone.addItem("Knife");

        System.out.println(baseWarrior);
        System.out.println(firstClone);
    }
}