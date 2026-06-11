package com.example.designpattern.behavioral.templatemethod;

public class TemplateMethodDemo {
    public static void main(String[] args) {
        OrderExportTemplate csvExport = new CsvOrderExport();
        OrderExportTemplate jsonExport = new JsonOrderExport();

        System.out.println(csvExport.export("ORDER-1001"));
        System.out.println(jsonExport.export("ORDER-1001"));
    }
}
