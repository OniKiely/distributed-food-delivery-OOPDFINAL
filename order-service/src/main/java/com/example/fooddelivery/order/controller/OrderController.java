package com.example.fooddelivery.order.controller;

import com.example.fooddelivery.order.model.OrderRequest;
import com.example.fooddelivery.order.model.OrderResponse;
import com.example.fooddelivery.order.patterns.command.AcceptOrderCommand;
import com.example.fooddelivery.order.patterns.command.CancelOrderCommand;
import com.example.fooddelivery.order.patterns.command.CommandHandler;
import com.example.fooddelivery.order.patterns.command.PlaceOrderCommand;
import com.example.fooddelivery.order.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    private final CommandHandler commandHandler = new CommandHandler();

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@RequestBody OrderRequest request) {
        PlaceOrderCommand command = new PlaceOrderCommand(orderService, request);
        commandHandler.handle(command);
        return orderService.toResponse(command.result());
    }

    @GetMapping("/{orderId}")
    public OrderResponse getOrder(@PathVariable("orderId") String orderId) {
        return orderService.toResponse(orderService.getOrder(orderId));
    }

    @DeleteMapping("/{orderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelOrder(@PathVariable("orderId") String orderId) {
        commandHandler.handle(new CancelOrderCommand(orderService, orderId));
    }

    @PatchMapping("/{orderId}/status")
    public OrderResponse acceptOrder(@PathVariable("orderId") String orderId) {
        commandHandler.handle(new AcceptOrderCommand(orderService, orderId));
        return orderService.toResponse(orderService.getOrder(orderId));
    }
}
