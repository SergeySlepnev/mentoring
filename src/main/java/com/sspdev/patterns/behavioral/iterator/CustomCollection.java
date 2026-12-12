package com.sspdev.patterns.behavioral.iterator;

public interface CustomCollection<T> {

    CustomIterator<T> createIterator();
}