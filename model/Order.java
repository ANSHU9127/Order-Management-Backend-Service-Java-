package com.order.model;

public class Order {
    private int id;
    private String item;
    private int quantity;
    private double price;

    public Order(int id, String item, int quantity, double price) {
        this.id = id;
        this.item = item;
        this.quantity = quantity;
        this.price = price;
    }

    public int getId() { return id; }
    public String getItem() { return item; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}