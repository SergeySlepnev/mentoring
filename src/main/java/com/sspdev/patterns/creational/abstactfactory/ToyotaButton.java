package com.sspdev.patterns.creational.abstactfactory;

public class ToyotaButton implements Button {

    @Override
    public void create() {
        System.out.println("Created toyota buttons.");
    }
}
