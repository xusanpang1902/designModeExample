package com.example.designpattern.behavioral.templatemethod;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderExportTemplateTest {
    @Test
    void shouldExportOrderAsCsv() {
        OrderExportTemplate export = new CsvOrderExport();

        String result = export.export("ORDER-1001");

        assertEquals("uploaded:ORDER-1001,PAID,199.00", result);
    }

    @Test
    void shouldExportOrderAsJson() {
        OrderExportTemplate export = new JsonOrderExport();

        String result = export.export("ORDER-1001");

        assertEquals("uploaded:{\"orderNo\":\"ORDER-1001\",\"status\":\"PAID\",\"amount\":\"199.00\"}", result);
    }
}
