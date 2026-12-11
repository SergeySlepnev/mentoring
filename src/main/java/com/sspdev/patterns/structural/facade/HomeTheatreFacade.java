package com.sspdev.patterns.structural.facade;

public class HomeTheatreFacade {

    private final Tv tv;
    private final SoundSystem soundSystem;
    private final Lights lights;

    public HomeTheatreFacade(Tv tv, SoundSystem soundSystem, Lights lights) {
        this.tv = tv;
        this.soundSystem = soundSystem;
        this.lights = lights;
    }

    public void watchMovie() {
        tv.turnOn();
        tv.setHdmi();
        soundSystem.turnOn();
        soundSystem.setVolume(10);
        lights.setLightsLeve(25);
    }
}