package com.sspdev.patterns.creational.abstractfactory;

public interface AbstractCarInteriorFactory {

    Button createButton();

    Dashboard createDashboard();
}