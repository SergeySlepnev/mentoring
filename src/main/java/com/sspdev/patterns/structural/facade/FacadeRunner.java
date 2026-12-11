package com.sspdev.patterns.structural.facade;

public class FacadeRunner {

    public static void main(String[] args) {
        var tv = new Tv();
        var soundSystem = new SoundSystem();
        var lights = new Lights();

        var homeTheatre = new HomeTheatreFacade(tv, soundSystem, lights);

        homeTheatre.watchMovie();
    }
}