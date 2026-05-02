package com.canteen.repository;

import com.canteen.model.MenuItem;
import com.canteen.model.Order;
import com.canteen.model.OrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CanteenRepository {
    private static List<MenuItem> menu = new ArrayList<>();
    private static Map<String, Order> orders = new ConcurrentHashMap<>();

    static {
        // Sample Menu Data
        menu.add(new MenuItem(1, "Signature Burger", "Gourmet grilled chicken with artisan lettuce", 150.0, "Fast Food", "images/burger.png"));
        menu.add(new MenuItem(2, "Tuscan Pasta", "Creamy white sauce pasta with fresh herbs", 120.0, "Main Course", "images/pasta.png"));
        menu.add(new MenuItem(3, "Exotic Juice", "Pure seasonal fruit juice blend", 60.0, "Beverages", "images/juice.png"));
        menu.add(new MenuItem(4, "Velvet Brownie", "Rich dark chocolate with roasted walnuts", 80.0, "Dessert", "images/brownie.png"));
    }

    public List<MenuItem> getMenu() {
        return menu;
    }

    public void addOrder(Order order) {
        orders.put(order.getId(), order);
    }

    public Order getOrder(String orderId) {
        return orders.get(orderId);
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public List<Order> getPendingOrders() {
        return orders.values().stream()
                .filter(o -> o.getStatus() == OrderStatus.PENDING || o.getStatus() == OrderStatus.PREPARING)
                .collect(Collectors.toList());
    }

    public void updateOrderStatus(String orderId, OrderStatus status) {
        Order order = orders.get(orderId);
        if (order != null) {
            order.setStatus(status);
        }
    }
}
