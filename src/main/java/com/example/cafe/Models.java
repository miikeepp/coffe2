package com.example.cafe;

import java.util.List;

/**
 * Models for the Coffee Shop application.
 * All classes use simple POJOs with getters/setters.
 */

public class Models {

    // Product model (menu items)
    public static class Product {
        private long id;
        private String name;
        private String type; // DRINK or FOOD
        private double price;

        public Product() {}

        public Product(long id, String name, String type, double price) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.price = price;
        }

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public double getPrice() { return price; }
        public void setPrice(double price) { this.price = price; }
    }

    // OrderItem model (product + quantity in an order)
    public static class OrderItem {
        private long productId;
        private String productName;
        private double unitPrice;
        private int quantity;

        public OrderItem() {}

        public OrderItem(long productId, String productName, double unitPrice, int quantity) {
            this.productId = productId;
            this.productName = productName;
            this.unitPrice = unitPrice;
            this.quantity = quantity;
        }

        public long getProductId() { return productId; }
        public void setProductId(long productId) { this.productId = productId; }

        public String getProductName() { return productName; }
        public void setProductName(String productName) { this.productName = productName; }

        public double getUnitPrice() { return unitPrice; }
        public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getSubtotal() {
            return unitPrice * quantity;
        }
    }

    // Order model
    public static class Order {
        private long id;
        private String customerName;
        private List<OrderItem> items;
        private String status; // PENDING, PREPARING, READY, CANCELLED
        private long createdAt;

        public Order() {}

        public Order(long id, String customerName, List<OrderItem> items) {
            this.id = id;
            this.customerName = customerName;
            this.items = items;
            this.status = "PENDING";
            this.createdAt = System.currentTimeMillis();
        }

        public long getId() { return id; }
        public void setId(long id) { this.id = id; }

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public List<OrderItem> getItems() { return items; }
        public void setItems(List<OrderItem> items) { this.items = items; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public long getCreatedAt() { return createdAt; }
        public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }

        // Calculate total price from items
        public double getTotal() {
            return items.stream()
                    .mapToDouble(OrderItem::getSubtotal)
                    .sum();
        }
    }
}
