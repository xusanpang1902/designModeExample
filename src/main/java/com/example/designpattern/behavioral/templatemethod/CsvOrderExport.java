package com.example.designpattern.behavioral.templatemethod;

public class CsvOrderExport extends OrderExportTemplate {
    @Override
    protected String render(OrderSnapshot snapshot) {
        return snapshot.orderNo() + "," + snapshot.status() + "," + snapshot.amount();
    }
}
