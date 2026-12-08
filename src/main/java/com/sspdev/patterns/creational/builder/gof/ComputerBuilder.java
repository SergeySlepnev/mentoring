package com.sspdev.patterns.creational.builder.gof;

public interface ComputerBuilder {

    void buildCpu();

    void buildRam();

    void buildStorage();

    void buildGpu();

    void buildHasWiFi();

    Computer getResult();
}