package com.sspdev.patterns.structural.adapter;

public class XmlToJsonReaderAdapter implements JsonReader {

    private final XmlReader xmlReader;

    public XmlToJsonReaderAdapter(XmlReader xmlReader) {
        this.xmlReader = xmlReader;
    }

    @Override
    public void readJson() {
        xmlReader.readXml();
    }
}