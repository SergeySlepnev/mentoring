package com.sspdev.patterns.behavioral.template;

public class Coffee extends HotDrink {

    @Override
    protected void brew() {
        System.out.println("Brew coffee.");
    }

    @Override
    protected void addAdditives() {
        System.out.println("Add milk and sugar");
    }

    @Override
    protected boolean customerWantsAdditives() {
        return false;
    }
}