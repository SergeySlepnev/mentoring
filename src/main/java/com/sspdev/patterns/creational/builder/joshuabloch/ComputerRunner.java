package com.sspdev.patterns.creational.builder.joshuabloch;

public class ComputerRunner {
    public static void main(String[] args) {

        var gamingPC = new Computer.Builder("Intel core i9", "32 Gb")
                .storage("very powerful")
                .gpu("really cool")
                .hasWiFi(true)
                .build();

        var officePC = new Computer.Builder("Inter Core i3", "4 Gb")
                .hasWiFi(true)
                .build();

        System.out.println(gamingPC);
        System.out.println(officePC);
    }
}