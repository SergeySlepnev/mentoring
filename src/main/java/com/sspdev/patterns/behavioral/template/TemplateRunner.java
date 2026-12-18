package com.sspdev.patterns.behavioral.template;

/**
 * Реализация паттерна "Шаблонный метод" (Template).
 * Суть примера — создание алгоритма приготовления горячих напитков в шаблонном методе {@link HotDrink#make()}.
 * Конкретные напитки ({@link Tea}, {@link Coffee}) переопределяют отдельные шаги заваривания ({@link HotDrink#brew()})
 * и добавления ингредиентов ({@link HotDrink#addAdditives()}), а также могут влиять на ход выполнения через метод-хук
 * {@link HotDrink#customerWantsAdditives()}, не меняя общий алгоритм приготовления.
 */

public class TemplateRunner {

    public static void main(String[] args) {

        HotDrink tea = new Tea();
        HotDrink coffee = new Coffee();

        tea.make();

        System.out.println("*****************************************");

        coffee.make();
    }
}