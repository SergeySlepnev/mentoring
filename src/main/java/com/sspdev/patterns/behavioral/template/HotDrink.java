package com.sspdev.patterns.behavioral.template;

public abstract class HotDrink {

    public final void make() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsAdditives()) {
            addAdditives();
        }
    }

    private void boilWater() {
        System.out.println("Boil water.");
    }

    private void pourInCup() {
        System.out.println("Pour in cup");
    }

    protected abstract void brew();
    protected abstract void addAdditives();

    protected boolean customerWantsAdditives() {
        return true;
    }
}