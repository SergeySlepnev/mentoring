package com.sspdev.patterns.structural.decorator;

public class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee baseCoffee) {
        super(baseCoffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + " Add milk.";
    }

    @Override
    public double getCost() {
        return super.getCost() + 50;
    }
}