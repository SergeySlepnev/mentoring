package com.sspdev.patterns.creational.builder.gof;

/**
 * Реализация паттерна "Строитель" (Builder) в варианте GoF.
 * Суть примера — пошаговое создание сложного объекта ({@link Computer}).
 * Директор ({@link ComputerDirector#buildGamingComputer(ComputerBuilder)})
 * задаёт строгий порядок шагов через интерфейс {@link ComputerBuilder}, конкретный строитель
 * ({@link GamingComputerBuilder}) заполняет комплектующие, а готовый результат возвращается
 * методом {@link ComputerBuilder#getResult()}.
 */

public class ComputerRunner {

    public static void main(String[] args) {

        var computerDirector = new ComputerDirector();
        ComputerBuilder gamingPcBuilder = new GamingComputerBuilder();
        computerDirector.buildGamingComputer(gamingPcBuilder);
        var gamingComputer = gamingPcBuilder.getResult();

        System.out.println(gamingComputer);
    }
}