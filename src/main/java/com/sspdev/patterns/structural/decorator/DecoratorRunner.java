package com.sspdev.patterns.structural.decorator;

public class DecoratorRunner {

    public static void main(String[] args) {
        Coffee baseCoffee = new SimpleCoffee();
        System.out.println(baseCoffee.getDescription());
        System.out.println(baseCoffee.getCost());

        baseCoffee = new MilkDecorator(baseCoffee);
        System.out.println(baseCoffee.getDescription());
        System.out.println(baseCoffee.getCost());

        var coffeeWithMilkAndSugar = new SugarDecorator(new MilkDecorator(new CoffeeDecorator(new SimpleCoffee())));
        System.out.println(coffeeWithMilkAndSugar.getDescription());
        System.out.println(coffeeWithMilkAndSugar.getCost());
    }
}