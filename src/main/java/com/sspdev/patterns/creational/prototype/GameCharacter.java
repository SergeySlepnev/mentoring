package com.sspdev.patterns.creational.prototype;

import java.util.ArrayList;
import java.util.List;

public class GameCharacter implements Prototype<GameCharacter> {

    private String name;
    private int health;
    private List<String> inventory;

    public GameCharacter(String name, int id, List<String> inventory) {
        this.name = name;
        this.health = id;
        this.inventory = inventory;
    }

    private GameCharacter(GameCharacter sourceCharacter) {
        this.name = sourceCharacter.name;
        this.health = sourceCharacter.health;
        this.inventory = new ArrayList<>(sourceCharacter.inventory);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void addItem(String item) {
        this.inventory.add(item);
    }

    @Override
    public GameCharacter cloneObject() {
        return new GameCharacter(this);
    }

    @Override
    public String toString() {
        return "GameCharacter{" +
                "name='" + name + '\'' +
                ", health=" + health +
                ", inventory=" + inventory +
                '}';
    }
}
