package com.sspdev.patterns.structural.adapter;

public class JsonReaderRunner {

    public static void main(String[] args) {
        JsonReader jsonReader = new XmlToJsonReaderAdapter();
        jsonReader.readJson();
    }
}