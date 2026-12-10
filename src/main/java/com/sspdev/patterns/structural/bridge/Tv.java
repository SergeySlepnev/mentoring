package com.sspdev.patterns.structural.bridge;

public class Tv implements Device {

    @Override
    public void turnOn() {
        System.out.println("TV turned on.");
    }

    @Override
    public void turnOff() {
        System.out.println("TV turned off");

    }

    @Override
    public void setLevel(int level) {
        System.out.println("Volume set: " + level);
    }
}