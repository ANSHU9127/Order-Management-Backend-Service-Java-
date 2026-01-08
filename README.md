# Order Management Backend Service (Java)

## Overview
The Order Management Backend Service is a Java-based backend application that manages order creation and retrieval using a clean, layered architecture.
The project is built with plain Java to demonstrate strong backend fundamentals such as concurrency handling, data consistency, and object-oriented design.

## Tech Stack
- Language: Java
- Architecture: Controller → Service → Repository
- Concurrency: Thread-safe in-memory storage
- Frameworks: None (Core Java)

## Features
- Create and retrieve orders
- Thread-safe data handling using ConcurrentHashMap
- Clean separation of concerns
- Easy to extend with REST APIs or database integration

## Project Structure
order-management-service/
└── src/main/java/com/order/
    ├── controller/
    ├── service/
    ├── repository/
    └── model/

## How to Run
1. Compile: javac src/main/java/com/order/controller/OrderController.java
2. Run: java com.order.controller.OrderController

## Author
Anshu Kumar Roy
