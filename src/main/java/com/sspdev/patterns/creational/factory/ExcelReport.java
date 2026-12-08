package com.sspdev.patterns.creational.factory;

public class ExcelReport implements Report {

    @Override
    public void build() {
        System.out.println("Excel report was build");
    }

    @Override
    public void save() {
        System.out.println("Excel report was saved");
    }
}