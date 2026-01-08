package com.order.service;

import com.order.model.Order;
import com.order.repository.OrderRepository;

public class OrderService {
    private OrderRepository repository = new OrderRepository();

    public void createOrder(Order order) {
        repository.save(order);
    }

    public Order getOrder(int id) {
        return repository.findById(id);
    }
}