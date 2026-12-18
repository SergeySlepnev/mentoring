package com.sspdev.patterns.behavioral.interpreter;

/**
 * Реализация паттерна "Интерпретатор" (Interpreter)
 * Интерфейс {@link Expression} декларирует контракт {@link Expression#interpret()}.
 * Класс {@link NumberExpression}, реализующий интерфейс Expression, возвращает в методе {@link NumberExpression#interpret()} целое число,
 * которе было передано в конструктор при создании экземпляра NumberExpression.
 * Класс {@link AddExpression} содержит два поля NumberExpression и в методе {@link AddExpression#interpret()} возвращает сумму двух чисел,
 * складывая результаты вызовов метода {@link NumberExpression#interpret()} у обоих объектов NumberExpression.
 */

public class InterpreterRunner {

    public static void main(String[] args) {
        Expression five = new NumberExpression(5);
        Expression ten = new NumberExpression(10);
        Expression sum = new AddExpression(five, ten);

        System.out.println(sum.interpret());
    }
}