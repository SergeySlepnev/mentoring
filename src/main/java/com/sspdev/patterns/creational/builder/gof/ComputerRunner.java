package com.sspdev.patterns.creational.builder.gof;

public class ComputerRunner {
    public static void main(String[] args) {

        var computerDirector = new ComputerDirector();
        ComputerBuilder gamingPcBuilder = new GamingComputerBuilder();
        computerDirector.buildGamingComputer(gamingPcBuilder);
        var gamingComputer = gamingPcBuilder.getResult();

        System.out.println(gamingComputer);
    }
}
