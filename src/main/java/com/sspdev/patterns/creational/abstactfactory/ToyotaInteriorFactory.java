package com.sspdev.patterns.creational.abstactfactory;

public class ToyotaInteriorFactory implements AbstractCarInteriorFactory {

    @Override
    public Button createButton() {
        return new ToyotaButton();
    }

    @Override
    public Dashboard createDashboard() {
        return new ToyotaDashboard();
    }
}