package com.sspdev.patterns.behavioral.command;

public class CommandRunner {

    public static void main(String[] args) {
        var light = new Light();

        Command lightCommand = new TurnOnLightCommand(light);
        var remoteController = new RemoteController();

        remoteController.pressButton(lightCommand);
        remoteController.pressUndo();
    }
}