package com.sspdev.patterns.structural.facade;

/**
 * Реализация паттерна "Фасад" (Facade).
 * Суть примера — скрыть сложную настройку домашнего кинотеатра ({@link Tv}, {@link SoundSystem},
 * {@link Lights}) за простым единым интерфейсом {@link HomeTheatreFacade}. Вместо ручного вызова
 * множества методов у разных устройств весь сценарий запускается одной командой {@link HomeTheatreFacade#watchMovie()}.
 */

public class FacadeRunner {

    public static void main(String[] args) {
        var tv = new Tv();
        var soundSystem = new SoundSystem();
        var lights = new Lights();

        var homeTheatre = new HomeTheatreFacade(tv, soundSystem, lights);

        homeTheatre.watchMovie();
    }
}