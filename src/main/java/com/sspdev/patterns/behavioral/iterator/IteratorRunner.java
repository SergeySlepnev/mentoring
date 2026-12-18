package com.sspdev.patterns.behavioral.iterator;

/**
 * Реализация паттерна "Итератор" (Iterator);
 * Суть примера - существует книжная полка {@link BookShelf} с массивом книг, у каждой из которых есть название.
 * Для того, чтобы последовательно просмотреть все книги на полке, {@link BookShelf} содержит внутренний класс {@link com.sspdev.patterns.behavioral.iterator.BookShelf.BookShelfIterator}
 * который реализует контракт для обхода коллекций через методы {@link CustomIterator#hasNext()} и {@link CustomIterator#next()}.
 * Интерфейс {@link CustomCollection} нужен для того, чтобы через его метод {@link CustomCollection#createIterator()} у коллекции можно было получить итератор.
 */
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