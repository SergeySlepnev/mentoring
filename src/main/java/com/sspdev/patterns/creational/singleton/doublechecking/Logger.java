package com.sspdev.patterns.creational.singleton.doublechecking;

/**
 * Реализация паттерна "Одиночка" (Singleton) с двойной проверкой блокировки (Double-Checked Locking).
 * Суть примера — гарантировать наличие единственного экземпляра {@link Logger} в многопоточной
 * среде.
 */

public class Logger {

    private static volatile Logger logger;

    private Logger() {
    }

    public static Logger getInstance() {
        if (logger == null) {
            synchronized (Logger.class) {
                if (logger == null) {
                    logger = new Logger();
                }
            }
        }
        return logger;
    }
}