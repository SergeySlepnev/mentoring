package com.sspdev.patterns.creational.factory;

import static com.sspdev.patterns.creational.factory.ReportFormat.*;

public class ReportRunner {
    public static void main(String[] args) {

        var reportFactory = new ReportFactory();

        var pdfReport = reportFactory.createReport(PDF);
        var excelReport = reportFactory.createReport(EXCEL);
        var csvReport = reportFactory.createReport(CSV);

        pdfReport.build();
        pdfReport.save();

        excelReport.build();
        excelReport.save();

        csvReport.build();
        csvReport.save();
    }
}