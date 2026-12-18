package com.sspdev.patterns.structural.flyweight;

/**
 * Реализация паттерна "Легковес" (Flyweight).
 * Суть примера — экономия оперативной памяти при отрисовке леса за счёт разделения состояния
 * объектов. Тяжёлые общие данные (название, цвет, текстура) вынесены в переиспользуемый класс
 * {@link TreeType} и кешируются в {@link TreeFactory#getTreeType(String, String, String)},
 * а лёгкие объекты {@link Tree} хранят только уникальные координаты и ссылку на общий тип.
 */

public class FlyweightRunner {

    public static void main(String[] args) {
        Tree tree1 = new Tree(10, 20, TreeFactory.getTreeType("Pine", "Green", "pine.png"));
        Tree tree2 = new Tree(15, 25, TreeFactory.getTreeType("Pine", "Green", "pine.png"));
        Tree tree3 = new Tree(50, 80, TreeFactory.getTreeType("Birch", "White", "birch.png"));
        Tree tree4 = new Tree(60, 90, TreeFactory.getTreeType("Pine", "Green", "pine.png"));

        tree1.draw();
        tree2.draw();
        tree3.draw();
        tree4.draw();
    }
}