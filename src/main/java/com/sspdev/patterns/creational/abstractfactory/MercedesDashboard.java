package com.sspdev.patterns.creational.abstractfactory;

public class MercedesDashboard implements Dashboard {

    @Override
    public void create() {
        System.out.println("Created mercedes dashboard");
    }
}