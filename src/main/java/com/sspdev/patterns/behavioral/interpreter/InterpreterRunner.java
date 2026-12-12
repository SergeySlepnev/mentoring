package com.sspdev.patterns.behavioral.interpreter;

public class InterpreterRunner {

    public static void main(String[] args) {
        Expression five = new NumberExpression(5);
        Expression ten = new NumberExpression(10);
        Expression sum = new AddExpression(five, ten);

        System.out.println(sum.interpret());
    }
}