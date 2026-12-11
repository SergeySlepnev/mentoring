package com.sspdev.patterns.structural.composite;

public class CompositeRunner {

    public static void main(String[] args) {

        OrderItem phone = new Product("Phone", 25000);
        OrderItem printer = new Product("Printer", 20000);
        OrderItem laptop = new Product("Laptop", 75000);

        Box box = new Box();

        box.addItem(phone);
        box.addItem(printer);
        box.addItem(laptop);

        var totalPrice = box.getPrice();

        System.out.println(totalPrice);
    }
}
