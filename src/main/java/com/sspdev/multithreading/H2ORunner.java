package com.sspdev.multithreading;

import java.util.concurrent.BrokenBarrierException;

public class H2ORunner {

    public static void main(String[] args) throws BrokenBarrierException, InterruptedException {
        var h2O = new H2O();
        String water = "HHHOOOHOHOOHO";

        for (char c : water.toCharArray()) {
            if (c == 'H') {
                new Thread(() -> {
                    try {
                        h2O.hydrogen(() -> System.out.println("H"));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        throw new RuntimeException(e);
                    }
                }).start();
            }
            if (c == 'O') {
                new Thread(() -> {
                    try {
                        h2O.oxygen(() -> System.out.println("O"));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }).start();
            }
        }
    }
}
