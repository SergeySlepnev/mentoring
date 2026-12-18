package com.sspdev.patterns.creational.abstractfactory;

public class MercedesButton implements Button {

    @Override
    public void create() {
        System.out.println("Created mercedes button");
    }
}