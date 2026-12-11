package com.sspdev.patterns.structural.facade;

public class SoundSystem {

    public void turnOn(){
        System.out.println("Sound system is turned on.");
    }

    public void setVolume(int level) {
        System.out.println("Volume is set: " + level);
    }
}