package com.sspdev.patterns.structural.bridge;

public class RemoteControl {

    private final Device device;

    public RemoteControl(Device device) {
        this.device = device;
    }

    public void powerOn() {
        device.turnOn();
    }

    public void powerOff() {
        device.turnOff();
    }

    public void changeLevel(int level) {
        device.setLevel(level);
    }
}