package com.sspdev.patterns.creational.factory;

public class CSVReport implements Report {

    @Override
    public void build() {
        System.out.println("CSV report was build");
    }

    @Override
    public void save() {
        System.out.println("CSV report was saved.");
    }
}
