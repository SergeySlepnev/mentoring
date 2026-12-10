package com.sspdev.patterns.structural.bridge;

public class Conditioner implements Device {

    @Override
    public void turnOn() {
        System.out.println("Condition turned on");
    }

    @Override
    public void turnOff() {
        System.out.println("Condition turned off");
    }

    @Override
    public void setLevel(int level) {
        System.out.println("Temperature set: " + level);
    }
}