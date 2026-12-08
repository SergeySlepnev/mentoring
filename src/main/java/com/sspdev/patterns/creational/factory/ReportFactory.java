package com.sspdev.patterns.creational.factory;

public class ReportFactory {

    public Report createReport(ReportFormat format) {
        return switch (format) {
            case PDF -> new PDFReport();
            case EXCEL -> new ExcelReport();
            case CSV -> new CSVReport();
            default -> throw new IllegalArgumentException("Wrong report format");
        };
    }
}