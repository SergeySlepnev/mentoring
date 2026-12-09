package com.sspdev.patterns.creational.singletone.enumversion;

public enum AppConfig {
    INSTANCE;

    private String environment = "RPOD";

    public String getEnvironment() {
        return environment;
    }

    public void setEnvironment(String environment) {
        this.environment = environment;
    }
}