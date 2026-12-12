package com.sspdev.patterns.behavioral.command;

public interface Command {

    void execute();
    void undo();
}