package com.sspdev.patterns.behavioral.template;

public class Tea extends HotDrink {

    @Override
    protected void brew() {
        System.out.println("Brew tea.");
    }

    @Override
    protected void addAdditives() {
        System.out.println("Add lemon.");
    }
}