package com.example.cafe;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Implements three design patterns:
 * 1. Singleton: InMemoryDatabase
 * 2. Factory Method: ProductFactory with DrinkFactory and FoodFactory
 * 3. Observer: See OrderEvents.java
 */

// Singleton: InMemoryDatabase holds all data and generates IDs
public class InMemoryDatabase {
    private static InMemoryDatabase instance;
    private final Map<Long, Models.Product> products;
    private final Map<Long, Models.Order> orders;
    private final AtomicLong productIdGenerator;
    private final AtomicLong orderIdGenerator;

    private InMemoryDatabase() {
        this.products = new LinkedHashMap<>();
        this.orders = new LinkedHashMap<>();
        this.productIdGenerator = new AtomicLong(0);
        this.orderIdGenerator = new AtomicLong(0);
    }

    public static synchronized InMemoryDatabase getInstance() {
        if (instance == null) {
            instance = new InMemoryDatabase();
        }
        return instance;
    }

    // Product operations
    public void addProduct(Models.Product product) {
        products.put(product.getId(), product);
    }

    public Models.Product getProduct(long id) {
        return products.get(id);
    }

    public Collection<Models.Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    // Order operations
    public void addOrder(Models.Order order) {
        orders.put(order.getId(), order);
    }

    public Models.Order getOrder(long id) {
        return orders.get(id);
    }

    public Collection<Models.Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    // ID generators
    public long nextProductId() {
        return productIdGenerator.incrementAndGet();
    }

    public long nextOrderId() {
        return orderIdGenerator.incrementAndGet();
    }
}

// Abstract factory for creating products
public abstract class ProductFactory {
    public abstract Models.Product createProduct(long id, String name, double price);

    public static class DrinkFactory extends ProductFactory {
        @Override
        public Models.Product createProduct(long id, String name, double price) {
            return new Models.Product(id, name, "DRINK", price);
        }
    }

    public static class FoodFactory extends ProductFactory {
        @Override
        public Models.Product createProduct(long id, String name, double price) {
            return new Models.Product(id, name, "FOOD", price);
        }
    }
}
