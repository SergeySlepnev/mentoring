package com.sspdev.patterns.behavioral.memento;

/**
 * Реализация паттерна "Хранитель" (Memento).
 * Суть примера — текущее состояние игровой сессии {@link GameSession} (уровень, здоровье, локация и инвентарь)
 * сохраняется в виде неизменяемого состояния {@link GameSave} через метод {@link GameSession#save()} и передается
 * на хранение в менеджер слотов {@link SaveManager}. После поражения персонажа игра загружает нужный снимок
 * по имени слота и полностью восстанавливает прежний прогресс с помощью {@link GameSession#load(GameSave)}.
 */

public class MementoRunner {

    public static void main(String[] args) throws InterruptedException {
        var game = new GameSession(3, 100, "Ocean");
        var saveManager = new SaveManager();

        game.play(4, 80, "City", "Gun");
        System.out.println(game);
        saveManager.saveGame("Autosaving", game.save());

        Thread.sleep(2000);

        game.play(5, 75, "House", "Knife");
        System.out.println(game);
        saveManager.saveGame("Before big boss", game.save());

        Thread.sleep(2000);

        game.play(5, 0, "Calf", null);
        System.out.println("After fighting: " + game);

        System.out.println("Loading slot Before big boss");
        var checkpoint = saveManager.loadGame("Before big boss");

        game.load(checkpoint);

        System.out.println("After loading: " + game);
    }
}