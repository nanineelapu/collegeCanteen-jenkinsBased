package com.canteen.controller;

import com.canteen.service.CanteenService;
import com.canteen.worker.OrderWorker;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class AppContextListener implements ServletContextListener {
    private Thread workerThread;
    private OrderWorker worker;

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("Application Context Initialized. Starting Order Worker...");
        CanteenService service = new CanteenService();
        worker = new OrderWorker(service);
        workerThread = new Thread(worker);
        workerThread.start();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        System.out.println("Application Context Destroyed. Stopping Order Worker...");
        if (worker != null) {
            worker.stop();
        }
        if (workerThread != null) {
            workerThread.interrupt();
        }
    }
}
