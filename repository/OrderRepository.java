package com.order.repository;

import com.order.model.Order;
import java.util.concurrent.ConcurrentHashMap;

public class OrderRepository {
    private ConcurrentHashMap<Integer, Order> store = new ConcurrentHashMap<>();

    public void save(Order order) {
        store.put(order.getId(), order);
    }

    public Order findById(int id) {
        return store.get(id);
    }
}