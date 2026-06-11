package com.example.designpattern.behavioral.templatemethod;

public class JsonOrderExport extends OrderExportTemplate {
    @Override
    protected String render(OrderSnapshot snapshot) {
        return "{\"orderNo\":\"" + snapshot.orderNo()
                + "\",\"status\":\"" + snapshot.status()
                + "\",\"amount\":\"" + snapshot.amount() + "\"}";
    }
}
