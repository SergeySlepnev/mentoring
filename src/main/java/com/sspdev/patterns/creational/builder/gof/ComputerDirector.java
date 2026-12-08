package com.sspdev.patterns.creational.builder.gof;

public class ComputerDirector {

    public void buildGamingComputer(ComputerBuilder builder) {
        builder.buildCpu();
        builder.buildRam();
        builder.buildGpu();
        builder.buildStorage();
        builder.buildHasWiFi();
    }


}
