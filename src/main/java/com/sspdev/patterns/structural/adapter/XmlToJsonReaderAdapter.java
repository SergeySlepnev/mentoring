package com.sspdev.patterns.structural.adapter;

public class XmlToJsonReaderAdapter implements JsonReader {

    private final XmlReader xmlReader = new XmlReader();

    @Override
    public void readJson() {
        xmlReader.readXml();
    }
}
