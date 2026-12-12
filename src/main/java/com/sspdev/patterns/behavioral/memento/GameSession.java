package com.sspdev.patterns.behavioral.memento;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class GameSession {

    private int level;
    private int health;
    private String location;
    private final List<String> inventory = new ArrayList<>();

    public GameSession(int level, int health, String location) {
        this.level = level;
        this.health = health;
        this.location = location;
    }

    public void play(int newLevel, int newHealth, String newLocation, String item) {
        this.level = newLevel;
        this.health = newHealth;
        this.location = newLocation;
        if (item != null) {
            this.inventory.add(item);
        }
    }

    public GameSave save() {
        return new GameSave(level, health, location, inventory, LocalDateTime.now());
    }

    public void load(GameSave save) {
        this.level = save.level();
        this.health = save.health();
        this.location = save.location();
        this.inventory.clear();
        this.inventory.addAll(save.inventory());
    }

    @Override
    public String toString() {
        return "GameSession{" +
                "level=" + level +
                ", health=" + health +
                ", location='" + location + '\'' +
                ", inventory=" + inventory +
                '}';
    }
}