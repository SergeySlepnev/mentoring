package com.sspdev.patterns.behavioral.memento;

import java.time.LocalDateTime;
import java.util.List;

public record GameSave(
        int level,
        int health,
        String location,
        List<String> inventory,
        LocalDateTime dateTime
) {

    public GameSave {
        inventory = List.copyOf(inventory);
    }
}