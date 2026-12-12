package com.sspdev.patterns.behavioral.iterator;

import java.util.NoSuchElementException;

public class BookShelf implements CustomCollection<String> {

    public final String[] books;
    private int index = 0;

    public BookShelf(int capacity) {
        this.books = new String[capacity];
    }

    public void addBook(String title) {
        if (index < books.length) {
            books[index++] = title;
        }
    }

    @Override
    public CustomIterator<String> createIterator() {
        return new BookShelfIterator();
    }

    private class BookShelfIterator implements CustomIterator<String> {

        private int currentIndex;

        @Override
        public boolean hasNext() {
            return currentIndex < index;
        }

        @Override
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return books[currentIndex++];
        }
    }
}