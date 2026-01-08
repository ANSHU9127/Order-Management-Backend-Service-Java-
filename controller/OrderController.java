package com.order.controller;

import com.order.model.Order;
import com.order.service.OrderService;

public class OrderController {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        service.createOrder(new Order(1, "Burger", 2, 199.0));
        System.out.println(service.getOrder(1).getItem());
    }
}