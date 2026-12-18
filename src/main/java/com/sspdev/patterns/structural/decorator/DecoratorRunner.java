package com.sspdev.patterns.structural.decorator;

/**
 * Реализация паттерна "Декоратор" (Decorator).
 * Суть примера — динамическое добавление новых свойств к базовому кофе ({@link SimpleCoffee})
 * путём его оборачивания в классы-декораторы ({@link MilkDecorator}, {@link SugarDecorator}).
 * Все участники реализуют общий интерфейс {@link Coffee}, поэтому декораторы можно накладывать
 * друг на друга, по цепочке дополняя описание ({@link Coffee#getDescription()})
 * и итоговую стоимость ({@link Coffee#getCost()}).
 */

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