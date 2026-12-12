package com.sspdev.patterns.behavioral.command;

public class RemoteController {

    private Command lastCommand;

    public void pressButton(Command command) {
        command.execute();
        lastCommand = command;
    }

    public void pressUndo() {
        if (lastCommand != null) {
            System.out.println("Cancellation of an action");
            lastCommand.undo();
        }
    }
}