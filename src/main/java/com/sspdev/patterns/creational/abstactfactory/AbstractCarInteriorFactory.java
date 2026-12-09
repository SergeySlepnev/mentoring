package com.sspdev.patterns.creational.abstactfactory;

public interface AbstractCarInteriorFactory {

    Button createButton();

    Dashboard createDashboard();
}