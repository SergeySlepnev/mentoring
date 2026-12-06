package com.sspdev.multithreading;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Semaphore;

public class H2O {

    private static final int NUMBER_OF_HYDROGEN = 2;
    private static final int NUMBER_OF_OXYGEN = 1;

    private final Semaphore hydrogenSemaphore = new Semaphore(NUMBER_OF_HYDROGEN);
    private final Semaphore oxygenSemaphore = new Semaphore(NUMBER_OF_OXYGEN);
    private final CyclicBarrier cyclicBarrier = new CyclicBarrier(NUMBER_OF_HYDROGEN + NUMBER_OF_OXYGEN, () -> {
        hydrogenSemaphore.release(NUMBER_OF_HYDROGEN);
        oxygenSemaphore.release(NUMBER_OF_OXYGEN);
    });

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogenSemaphore.acquire();
        try {
            releaseHydrogen.run();
            cyclicBarrier.await();
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygenSemaphore.acquire();
        try {
            releaseOxygen.run();
            cyclicBarrier.await();
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }
}