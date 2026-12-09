package com.sspdev.patterns.creational.abstactfactory;

public class MercedesButton implements Button{

    @Override
    public void create() {
        System.out.println("Created mercedes button");
    }
}
