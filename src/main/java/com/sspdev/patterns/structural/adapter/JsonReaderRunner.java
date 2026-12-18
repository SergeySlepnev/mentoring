package com.sspdev.patterns.structural.adapter;

/**
 * Реализация паттерна "Адаптер" (Adapter).
 * Суть примера — "подружить" несовместимые интерфейсы: клиентский код ожидает работу через
 * {@link JsonReader}, но у нас есть только класс {@link XmlReader}. Адаптер ({@link XmlToJsonReaderAdapter})
 * реализует нужный интерфейс и внутри метода {@link XmlToJsonReaderAdapter#readJson()} перенаправляет
 * вызов к {@link XmlReader#readXml()}.
 */

public class JsonReaderRunner {

    public static void main(String[] args) {
        JsonReader jsonReader = new XmlToJsonReaderAdapter(new XmlReader());
        jsonReader.readJson();
    }
}