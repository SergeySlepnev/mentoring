package com.sspdev.patterns.behavioral.iterator;

public class IteratorRunner {

    public static void main(String[] args) {
        var bookShelf = new BookShelf(3);

        bookShelf.addBook("Clean architecture");
        bookShelf.addBook("Spring in action");
        bookShelf.addBook("Multithreading");

        var bookShelfIterator = bookShelf.createIterator();

        while (bookShelfIterator.hasNext()) {
            System.out.println("Book: " + bookShelfIterator.next());
        }
    }
}