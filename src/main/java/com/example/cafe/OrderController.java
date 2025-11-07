package com.example.cafe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.*;
import java.util.*;

/**
 * REST Controller for Order Management.
 * POST /api/orders - create new order (publishes OrderCreatedEvent).
 * GET /api/orders - list all orders.
 * PATCH /api/orders/{id}/status - update order status (publishes OrderStatusChangedEvent).
 */

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private ApplicationContext applicationContext;

    /**
     * POST /api/orders
     * Creates a new order.
     * Body: { "customerName": "John", "items": [{ "productId": 1, "quantity": 2 }] }
     */
    @PostMapping
    public Models.Order createOrder(@RequestBody CreateOrderRequest request) {
        InMemoryDatabase db = InMemoryDatabase.getInstance();
        List<Models.OrderItem> orderItems = new ArrayList<>();

        // Build order items from request
        for (var itemReq : request.getItems()) {
            Models.Product product = db.getProduct(itemReq.getProductId());
            if (product != null) {
                orderItems.add(new Models.OrderItem(
                        product.getId(),
                        product.getName(),
                        product.getPrice(),
                        itemReq.getQuantity()
                ));
            }
        }

        // Create order
        long orderId = db.nextOrderId();
        Models.Order order = new Models.Order(orderId, request.getCustomerName(), orderItems);
        db.addOrder(order);

        // Publish OrderCreatedEvent (Observer pattern)
        applicationContext.publishEvent(
                new OrderCreatedEvent(this, orderId, request.getCustomerName(), order.getTotal())
        );

        return order;
    }

    /**
     * GET /api/orders
     * Returns all orders.
     */
    @GetMapping
    public Collection<Models.Order> getAllOrders() {
        return InMemoryDatabase.getInstance().getAllOrders();
    }

    /**
     * PATCH /api/orders/{id}/status
     * Updates order status and publishes OrderStatusChangedEvent.
     * Query param: value=PREPARING|READY|CANCELLED
     */
    @PatchMapping("/{id}/status")
    public Models.Order updateOrderStatus(@PathVariable long id, @RequestParam String value) {
        InMemoryDatabase db = InMemoryDatabase.getInstance();
        Models.Order order = db.getOrder(id);

        if (order != null) {
            order.setStatus(value);

            // Publish OrderStatusChangedEvent (Observer pattern)
            applicationContext.publishEvent(
                    new OrderStatusChangedEvent(this, id, value)
            );
        }

        return order;
    }

    // Request DTO for creating orders
    public static class CreateOrderRequest {
        private String customerName;
        private List<OrderItemRequest> items;

        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }

        public List<OrderItemRequest> getItems() { return items; }
        public void setItems(List<OrderItemRequest> items) { this.items = items; }
    }

    public static class OrderItemRequest {
        private long productId;
        private int quantity;

        public long getProductId() { return productId; }
        public void setProductId(long productId) { this.productId = productId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}
