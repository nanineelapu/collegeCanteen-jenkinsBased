package com.canteen.worker;

import com.canteen.model.Order;
import com.canteen.model.OrderStatus;
import com.canteen.service.CanteenService;

import java.util.List;

public class OrderWorker implements Runnable {
    private CanteenService canteenService;
    private boolean running = true;

    public OrderWorker(CanteenService canteenService) {
        this.canteenService = canteenService;
    }

    public void stop() {
        this.running = false;
    }

    @Override
    public void run() {
        System.out.println("Order Worker Started...");
        while (running) {
            try {
                List<Order> activeOrders = canteenService.getActiveOrders();
                for (Order order : activeOrders) {
                    if (order.getStatus() == OrderStatus.PENDING) {
                        System.out.println("Worker: Picking up Order " + order.getId());
                        canteenService.processOrder(order.getId());
                        
                        // Simulate preparation time
                        Thread.sleep(5000); 
                        
                        System.out.println("Worker: Completing Order " + order.getId());
                        canteenService.completeOrder(order.getId());
                    }
                }
                Thread.sleep(2000); // Wait for new orders
            } catch (InterruptedException e) {
                System.err.println("Worker Interrupted: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
    }
}
