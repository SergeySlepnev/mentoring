package com.sspdev.patterns.creational.prototype;

import java.util.List;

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