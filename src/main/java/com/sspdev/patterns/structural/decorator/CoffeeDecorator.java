package com.sspdev.patterns.structural.decorator;

public class CoffeeDecorator implements Coffee {

    private final Coffee baseCoffee;

    public CoffeeDecorator(Coffee baseCoffee) {
        this.baseCoffee = baseCoffee;
    }

    @Override
    public String getDescription() {
        return baseCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return baseCoffee.getCost();
    }
}