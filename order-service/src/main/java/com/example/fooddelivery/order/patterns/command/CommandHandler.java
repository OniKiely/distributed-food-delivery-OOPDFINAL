package com.example.fooddelivery.order.patterns.command;

public class CommandHandler {
    public void handle(OrderCommand command) {
        command.execute();
    }
}
