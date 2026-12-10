package com.sspdev.patterns.structural.bridge;

public class BridgeRunner {
    public static void main(String[] args) {

        var tvDevice = new Tv();
        var conditionerDevice = new Conditioner();

        var tvRemoteControl = new RemoteControl(tvDevice);
        var contidionerRemoteControl = new RemoteControl(conditionerDevice);

        tvRemoteControl.powerOn();
        tvRemoteControl.powerOff();
        tvRemoteControl.changeLevel(50);

        contidionerRemoteControl.powerOn();
        contidionerRemoteControl.powerOff();
        contidionerRemoteControl.changeLevel(33);

    }
}