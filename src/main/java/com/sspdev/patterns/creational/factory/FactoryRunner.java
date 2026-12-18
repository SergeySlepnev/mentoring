package com.sspdev.patterns.creational.factory;

import static com.sspdev.patterns.creational.factory.ReportFormat.CSV;
import static com.sspdev.patterns.creational.factory.ReportFormat.EXCEL;
import static com.sspdev.patterns.creational.factory.ReportFormat.PDF;

/**
 * Реализация паттерна "Фабричный метод" (Simple Factory).
 * Суть примера — инкапсуляция логики создания отчётов разных форматов ({@link PDFReport},
 * {@link ExcelReport}, {@link CSVReport}) в едином классе {@link ReportFactory}. Клиент
 * передаёт нужный тип через перечисление {@link ReportFormat} в метод
 * {@link ReportFactory#createReport(ReportFormat)} и работает с результатом через общий
 * интерфейс {@link Report}, не завися от конкретных классов при создании объектов.
 */

public class FactoryRunner {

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