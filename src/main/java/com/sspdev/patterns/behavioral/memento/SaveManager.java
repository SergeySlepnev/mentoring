package com.sspdev.patterns.behavioral.memento;

import java.util.HashMap;
import java.util.Map;

public class SaveManager {

    private final Map<String, GameSave> savedSlots = new HashMap<>();

    public void saveGame(String slotName, GameSave save) {
        savedSlots.put(slotName, save);
        System.out.println("The game was saved in slot: " + slotName + ":" + save);
    }

    public GameSave loadGame(String slotName) {
        return savedSlots.get(slotName);
    }
}