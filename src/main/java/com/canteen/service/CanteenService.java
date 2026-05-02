package com.canteen.service;

import com.canteen.model.MenuItem;
import com.canteen.model.Order;
import com.canteen.model.OrderStatus;
import com.canteen.repository.CanteenRepository;

import java.util.List;
import java.util.UUID;

public class CanteenService {
    private CanteenRepository repository = new CanteenRepository();

    public List<MenuItem> getMenu() {
        return repository.getMenu();
    }

    public Order placeOrder(List<MenuItem> items, String customerName) {
        double total = items.stream().mapToDouble(MenuItem::getPrice).sum();
        String orderId = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        Order order = new Order(orderId, items, total, customerName);
        repository.addOrder(order);
        return order;
    }

    public List<Order> getActiveOrders() {
        return repository.getPendingOrders();
    }

    public Order getOrderDetails(String orderId) {
        return repository.getOrder(orderId);
    }

    public void processOrder(String orderId) {
        repository.updateOrderStatus(orderId, OrderStatus.PREPARING);
    }

    public void completeOrder(String orderId) {
        repository.updateOrderStatus(orderId, OrderStatus.READY);
    }
}
