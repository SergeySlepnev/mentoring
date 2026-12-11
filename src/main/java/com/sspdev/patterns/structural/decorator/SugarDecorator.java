package com.sspdev.patterns.structural.decorator;

public class SugarDecorator extends CoffeeDecorator {

    public SugarDecorator(Coffee baseCoffee) {
        super(baseCoffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Add sugar";
    }

    @Override
    public double getCost() {
        return super.getCost() + 30;
    }
}