package com.example.cafe;

import org.springframework.context.ApplicationEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Observer Pattern Implementation using Spring Events.
 * Events are published and handled by listeners.
 */

// OrderCreatedEvent
public class OrderCreatedEvent extends ApplicationEvent {
    private final long orderId;
    private final String customerName;
    private final double total;

    public OrderCreatedEvent(Object source, long orderId, String customerName, double total) {
        super(source);
        this.orderId = orderId;
        this.customerName = customerName;
        this.total = total;
    }

    public long getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public double getTotal() { return total; }
}

// OrderStatusChangedEvent
public class OrderStatusChangedEvent extends ApplicationEvent {
    private final long orderId;
    private final String newStatus;

    public OrderStatusChangedEvent(Object source, long orderId, String newStatus) {
        super(source);
        this.orderId = orderId;
        this.newStatus = newStatus;
    }

    public long getOrderId() { return orderId; }
    public String getNewStatus() { return newStatus; }
}

// Kitchen Display Listener
@Component
public class KitchenDisplayListener {
    @EventListener
    public void onOrderCreated(OrderCreatedEvent event) {
        System.out.println("[KITCHEN] New order #" + event.getOrderId() +
                " for " + event.getCustomerName() +
                " (Total: $" + String.format("%.2f", event.getTotal()) + ") - START PREPARING");
    }

    @EventListener
    public void onOrderStatusChanged(OrderStatusChangedEvent event) {
        if ("READY".equals(event.getNewStatus())) {
            System.out.println("[KITCHEN] Order #" + event.getOrderId() + " is READY for pickup!");
        }
    }
}

// Customer Notifier Listener
@Component
public class CustomerNotifierListener {
    @EventListener
    public void onOrderCreated(OrderCreatedEvent event) {
        System.out.println("[CUSTOMER] Hello " + event.getCustomerName() +
                "! Your order #" + event.getOrderId() + " has been received.");
    }

    @EventListener
    public void onOrderStatusChanged(OrderStatusChangedEvent event) {
        if ("READY".equals(event.getNewStatus())) {
            System.out.println("[CUSTOMER] Your order #" + event.getOrderId() + " is READY! Come pick it up!");
        } else if ("CANCELLED".equals(event.getNewStatus())) {
            System.out.println("[CUSTOMER] Your order #" + event.getOrderId() + " has been CANCELLED.");
        }
    }
}
