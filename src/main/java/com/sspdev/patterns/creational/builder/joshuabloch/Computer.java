package com.sspdev.patterns.creational.builder.joshuabloch;

public class Computer {

    private final String cpu;
    private final String ram;
    private final String storage;
    private final String gpu;
    private final boolean hasWiFi;

    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.hasWiFi = builder.hasWiFi;
    }

    @Override
    public String toString() {
        return "Computer{" +
                "cpu='" + cpu + '\'' +
                ", ram='" + ram + '\'' +
                ", storage='" + storage + '\'' +
                ", gpu='" + gpu + '\'' +
                ", hasWiFi=" + hasWiFi +
                '}';
    }

    public static class Builder {
        private final String cpu;
        private final String ram;

        private String storage = "256Gb SSD";
        private String gpu = "Integrated";
        private boolean hasWiFi = false;

        public Builder(String cpu, String ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

        public Builder storage(String storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }

        public Builder hasWiFi(boolean hasWiFi) {
            this.hasWiFi = hasWiFi;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}