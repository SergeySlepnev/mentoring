package com.sspdev.patterns.creational.factory;

public class PDFReport implements Report{

    @Override
    public void build() {
        System.out.println("PDF report was build");
    }

    @Override
    public void save() {
        System.out.println("PDF report was saved");
    }
}