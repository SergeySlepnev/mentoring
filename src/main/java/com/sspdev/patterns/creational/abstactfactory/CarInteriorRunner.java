package com.sspdev.patterns.creational.abstactfactory;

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