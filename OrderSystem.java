package com.Functional_Interfaces;

import java.util.*;
import java.util.function.*;

class Order {
    String id;
    double price;

    Order(String id, double price) {
        this.id = id;
        this.price = price;
    }
}

public class OrderSystem {
    public static void main(String[] args) {
        
        // 1. SUPPLIER: Generates a random ID for a new order
        Supplier<String> idGenerator = () -> "ORD-" + UUID.randomUUID().toString().substring(0, 5);
        
        // 2. PREDICATE: Checks if an order is expensive
        Predicate<Order> isExpensive = (o) -> o.price > 100.0;
        
        // 3. FUNCTION: Turns an Order into a formatted Invoice String
        Function<Order, String> invoiceCreator = (o) -> "Invoice for " + o.id + ": Total $" + o.price;
        
        // 4. CONSUMER: Actually "does" something (prints the invoice)
        Consumer<String> printer = (s) -> System.out.println("LOG: " + s);

        // --- THE PROCESS ---
        
        List<Order> orders = Arrays.asList(
            new Order(idGenerator.get(), 150.0),
            new Order(idGenerator.get(), 45.0),
            new Order(idGenerator.get(), 200.0)
        );

        for (Order o : orders) {
            if (isExpensive.test(o)) { // Predicate check
                String invoice = invoiceCreator.apply(o); // Function transform
                printer.accept(invoice); // Consumer action
            }
        }
    }
}