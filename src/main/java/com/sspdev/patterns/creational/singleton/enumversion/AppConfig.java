package com.sspdev.patterns.creational.singleton.enumversion;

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