package com.sspdev.patterns.behavioral.command;

/**
 * Реализация паттерна "Команда" (Command).
 * Команда {@link Command} представляет собой интерфейс с двумя методам - выполнить {@link Command#execute()} и отменить действие {@link Command#undo()}
 * Пульт управления {@link RemoteController} - класс, который содержит {@link Command}.
 * Устройство, которым управляет пульт управления - лампа {@link Light}. Устройство ничего не знает ни о команде, ни о пульте управления.
 * Класс {@link TurnOnLightCommand} - конкретная реализация интерфейса {@link Command} для класса {@link Light};
 */

public class CommandRunner {

    public static void main(String[] args) {
        var light = new Light();

        Command lightCommand = new TurnOnLightCommand(light);
        var remoteController = new RemoteController();

        remoteController.pressButton(lightCommand);
        remoteController.pressUndo();
    }
}