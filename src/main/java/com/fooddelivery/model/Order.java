package com.fooddelivery.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order implements Serializable {
    private final String orderId;
    private final String customerId;
    private final String restaurantId;
    private final List<OrderItem> items;
    private OrderStatus status;
    private String deliveryAgentId;
    private Location pickupLocation;
    private Location deliveryLocation;

    public Order(String customerId, String restaurantId, Location pickupLocation, Location deliveryLocation) {
        this.orderId = UUID.randomUUID().toString();
        this.customerId = customerId;
        this.restaurantId = restaurantId;
        this.items = new ArrayList<>();
        this.status = OrderStatus.CREATED;
        this.pickupLocation = pickupLocation;
        this.deliveryLocation = deliveryLocation;
    }

    public void addItem(String itemName, double price, int quantity) {
        items.add(new OrderItem(itemName, price, quantity));
    }

    public double getTotalPrice() {
        return items.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }

    // Getters and setters
    public String getOrderId() { return orderId; }
    public String getCustomerId() { return customerId; }
    public String getRestaurantId() { return restaurantId; }
    public List<OrderItem> getItems() { return items; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getDeliveryAgentId() { return deliveryAgentId; }
    public void setDeliveryAgentId(String deliveryAgentId) { this.deliveryAgentId = deliveryAgentId; }
    public Location getPickupLocation() { return pickupLocation; }
    public Location getDeliveryLocation() { return deliveryLocation; }

    public enum OrderStatus {
        CREATED,
        CONFIRMED,
        PREPARING,
        READY_FOR_PICKUP,
        PICKED_UP,
        IN_DELIVERY,
        DELIVERED,
        CANCELLED
    }

    private static class OrderItem implements Serializable {
        private final String itemName;
        private final double price;
        private final int quantity;

        public OrderItem(String itemName, double price, int quantity) {
            this.itemName = itemName;
            this.price = price;
            this.quantity = quantity;
        }

        public String getItemName() { return itemName; }
        public double getPrice() { return price; }
        public int getQuantity() { return quantity; }
    }
} 