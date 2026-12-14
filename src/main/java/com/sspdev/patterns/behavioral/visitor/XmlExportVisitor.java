package com.sspdev.patterns.behavioral.visitor;

public class XmlExportVisitor implements Visitor {

    @Override
    public void visitCircle(Circle circle) {
        System.out.println("<circle radius=\"" + circle.getRadius() + "\" />");
    }

    @Override
    public void visitRectangle(Rectangle rectangle) {
        System.out.println("<rectangle width=\"" + rectangle.getWidth() + "\" height=\"" + rectangle.getHeight() + "\" />");
    }
}