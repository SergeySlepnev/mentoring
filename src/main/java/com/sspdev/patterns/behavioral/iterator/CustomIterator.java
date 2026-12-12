package com.sspdev.patterns.behavioral.iterator;

public interface CustomIterator<T> {

    boolean hasNext();

    T next();
}