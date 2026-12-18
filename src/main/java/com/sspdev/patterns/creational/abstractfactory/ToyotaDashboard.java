package com.sspdev.patterns.creational.abstractfactory;

public class ToyotaDashboard implements Dashboard {

    @Override
    public void create() {
        System.out.println("Created toyota dashboard");
    }
}