package com.sspdev.patterns.behavioral.visitor;

public class Rectangle implements Shape {

    private final int width;
    private final int height;

    public Rectangle(int width, int heigh) {
        this.width = width;
        this.height = heigh;
    }

    @Override
    public void accept(Visitor visitor) {
        visitor.visitRectangle(this);
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}