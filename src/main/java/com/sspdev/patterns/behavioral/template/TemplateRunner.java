package com.sspdev.patterns.behavioral.template;

public class TemplateRunner {

    public static void main(String[] args) {

        HotDrink tea = new Tea();
        HotDrink coffee = new Coffee();

        tea.make();

        System.out.println("*****************************************");
        
        coffee.make();
    }
}