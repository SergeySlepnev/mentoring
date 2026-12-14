package com.sspdev.patterns.behavioral.visitor;

public interface Shape {

    void accept(Visitor visitor);
}