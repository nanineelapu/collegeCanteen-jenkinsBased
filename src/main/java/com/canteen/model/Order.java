package com.canteen.model;

import java.util.Date;
import java.util.List;

public class Order {
    private String id;
    private List<MenuItem> items;
    private double totalAmount;
    private OrderStatus status;
    private Date orderTime;
    private String customerName;

    public Order(String id, List<MenuItem> items, double totalAmount, String customerName) {
        this.id = id;
        this.items = items;
        this.totalAmount = totalAmount;
        this.customerName = customerName;
        this.status = OrderStatus.PENDING;
        this.orderTime = new Date();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<MenuItem> getItems() { return items; }
    public void setItems(List<MenuItem> items) { this.items = items; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public Date getOrderTime() { return orderTime; }
    public void setOrderTime(Date orderTime) { this.orderTime = orderTime; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
}
