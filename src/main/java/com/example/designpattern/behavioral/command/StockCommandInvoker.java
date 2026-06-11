package com.example.designpattern.behavioral.command;

import java.util.ArrayList;
import java.util.List;

public class StockCommandInvoker {
    private final List<OrderCommand> history = new ArrayList<>();

    public void submit(OrderCommand command) {
        command.execute();
        history.add(command);
    }

    public int historySize() {
        return history.size();
    }
}
