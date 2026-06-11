package com.example.designpattern.behavioral.command;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StockCommandInvokerTest {
    @Test
    void shouldExecuteAndRecordCommands() {
        StockService stockService = new StockService();
        StockCommandInvoker invoker = new StockCommandInvoker();

        invoker.submit(new ReserveStockCommand(stockService, "SKU-100", 3));
        invoker.submit(new ReleaseStockCommand(stockService, "SKU-100", 1));

        assertEquals(2, stockService.reservedQuantity("SKU-100"));
        assertEquals(2, invoker.historySize());
    }
}
