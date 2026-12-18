package com.sspdev.patterns.structural.proxy;

/**
 * Реализация паттерна "Заместитель" (Proxy).
 * Суть примера — контроль доступа и отложенная инициализация тяжёлого видеосервиса ({@link RealVideoService})
 * с помощью proxy-объекта ({@link ProxyVideoService}), реализующего тот же интерфейс {@link VideoService}.
 * При вызове {@link ProxyVideoService#playVideo(String)} proxy сначала проверяет права пользователя,
 * логирует запрос и только при необходимости создаёт реальный сервис, перенаправляя ему работу.
 */

public class ProxyRunner {

    public static void main(String[] args) {
        var unauthorizedProxy = new ProxyVideoService(false);
        unauthorizedProxy.playVideo("Dummy.mp4");

        System.out.println("*********************************");

        var authorizedProxy = new ProxyVideoService(true);
        authorizedProxy.playVideo("Proxy_pattern.mp4");
    }
}