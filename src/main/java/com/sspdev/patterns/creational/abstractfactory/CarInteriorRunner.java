package com.sspdev.patterns.creational.abstractfactory;

/**
 * Реализация паттерна "Абстрактная фабрика" (Abstract Factory).
 * Суть примера — создание компонентов салона автомобиля ({@link Button},
 * {@link Dashboard}) под конкретную марку через общий интерфейс {@link AbstractCarInteriorFactory}.
 * Клиент ({@link CarInteriorRunner}) не привязывается к конкретным классам деталей, а получает
 * нужную фабрику ({@link ToyotaInteriorFactory} или {@link MercedesInteriorFactory}) и собирает
 * совместимый интерьер через {@link AbstractCarInteriorFactory#createButton()} и
 * {@link AbstractCarInteriorFactory#createDashboard()}.
 */

public class CarInteriorRunner {

    private final Button button;
    private final Dashboard dashboard;

    public CarInteriorRunner(AbstractCarInteriorFactory factory) {
        this.button = factory.createButton();
        this.dashboard = factory.createDashboard();
    }

    private void createInterior() {
        button.create();
        dashboard.create();
    }

    public static void main(String[] args) {

        String carType = "Toyota";

        AbstractCarInteriorFactory factory = carType.equals("Toyota")
                ? new ToyotaInteriorFactory()
                : new MercedesInteriorFactory();

        var interiorRunner = new CarInteriorRunner(factory);
        interiorRunner.createInterior();
    }
}