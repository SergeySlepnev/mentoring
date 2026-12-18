package com.sspdev.patterns.creational.abstractfactory;

public class MercedesInteriorFactory implements AbstractCarInteriorFactory {

    @Override
    public Button createButton() {
        return new MercedesButton();
    }

    @Override
    public Dashboard createDashboard() {
        return new MercedesDashboard();
    }
}