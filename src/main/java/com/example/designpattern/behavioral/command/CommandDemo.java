package com.example.designpattern.behavioral.command;

public class CommandDemo {
    public static void main(String[] args) {
        StockService stockService = new StockService();
        StockCommandInvoker invoker = new StockCommandInvoker();

        invoker.submit(new ReserveStockCommand(stockService, "SKU-100", 3));
        invoker.submit(new ReleaseStockCommand(stockService, "SKU-100", 1));

        System.out.println("reserved quantity: " + stockService.reservedQuantity("SKU-100"));
        System.out.println("command history size: " + invoker.historySize());
    }
}
