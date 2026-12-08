package com.sspdev.patterns.creational.builder.gof;

public class GamingComputerBuilder implements ComputerBuilder {

    private Computer computer = new Computer();

    @Override
    public void buildCpu() {
        computer.setCpu("Inter Core i9");
    }

    @Override
    public void buildRam() {
        computer.setRam("32 Gb");
    }

    @Override
    public void buildStorage() {
        computer.setStorage("1Tb SSD");
    }

    @Override
    public void buildGpu() {
        computer.setGpu("Nvidia");
    }

    @Override
    public void buildHasWiFi() {
        computer.setHasWiFi(true);
    }

    @Override
    public Computer getResult() {
        return this.computer;
    }
}