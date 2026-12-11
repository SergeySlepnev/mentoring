package com.sspdev.patterns.structural.flyweight;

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