package com.sspdev.patterns.behavioral.visitor;

public class VisitorRunner {

    public static void main(String[] args) {
        Shape[] shapes = new Shape[]{new Circle(40), new Rectangle(10, 20)};
        Visitor xmlVisitor = new XmlExportVisitor();

        for (Shape shape : shapes) {
            shape.accept(xmlVisitor);
        }
    }
}