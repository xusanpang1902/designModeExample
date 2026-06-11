package com.example.designpattern.behavioral.templatemethod;

public abstract class OrderExportTemplate {
    public final String export(String orderNo) {
        OrderSnapshot snapshot = loadOrder(orderNo);
        validate(snapshot);
        String content = render(snapshot);
        return upload(content);
    }

    protected OrderSnapshot loadOrder(String orderNo) {
        return new OrderSnapshot(orderNo, "PAID", "199.00");
    }

    protected void validate(OrderSnapshot snapshot) {
        if (!"PAID".equals(snapshot.status())) {
            throw new IllegalStateException("only paid order can be exported");
        }
    }

    protected abstract String render(OrderSnapshot snapshot);

    protected String upload(String content) {
        return "uploaded:" + content;
    }
}
