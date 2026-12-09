package com.sspdev.patterns.creational.abstactfactory;

public class ToyotaDashboard implements Dashboard {

    @Override
    public void create() {
        System.out.println("Created toyota dashboard");
    }
}
