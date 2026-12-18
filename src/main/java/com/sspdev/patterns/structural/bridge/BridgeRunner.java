package com.sspdev.patterns.structural.bridge;

/**
 * Реализация паттерна "Мост" (Bridge).
 * Суть примера — разделить управление (пульт {@link RemoteControl}) и сами устройства
 * ({@link Device}, {@link Tv}, {@link Conditioner}).
 * Пульт содержит ссылку на интерфейс устройства и перенаправляет ему команды через методы
 * {@link RemoteControl#powerOn()}, {@link RemoteControl#powerOff()} и {@link RemoteControl#changeLevel(int)}.
 */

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