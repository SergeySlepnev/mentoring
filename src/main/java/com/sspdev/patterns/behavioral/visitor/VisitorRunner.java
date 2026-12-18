package com.sspdev.patterns.behavioral.visitor;

/**
 * Реализация паттерна "Посетитель" (Visitor).
 * Суть примера — вынести экспорт в XML ({@link XmlExportVisitor}) за пределы классов фигур
 * ({@link Circle}, {@link Rectangle}). Фигура принимает посетителя через метод {@link Shape#accept(Visitor)}
 * и вызывает нужный метод обработки ({@link Visitor#visitCircle(Circle)} или {@link Visitor#visitRectangle(Rectangle)}).
 */

public class VisitorRunner {

    public static void main(String[] args) {
        Shape[] shapes = new Shape[]{new Circle(40), new Rectangle(10, 20)};
        Visitor xmlVisitor = new XmlExportVisitor();

        for (Shape shape : shapes) {
            shape.accept(xmlVisitor);
        }
    }
}