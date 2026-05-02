package com.canteen.controller;

import com.canteen.model.MenuItem;
import com.canteen.model.Order;
import com.canteen.service.CanteenService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/canteen/*")
public class CanteenController extends HttpServlet {
    private CanteenService canteenService = new CanteenService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path == null || path.equals("/")) {
            req.setAttribute("menu", canteenService.getMenu());
            req.getRequestDispatcher("/menu.jsp").forward(req, resp);
        } else if (path.equals("/orders")) {
            req.setAttribute("orders", canteenService.getActiveOrders());
            req.getRequestDispatcher("/orders.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getPathInfo();
        if (path.equals("/placeOrder")) {
            String customerName = req.getParameter("customerName");
            String[] selectedItemIds = req.getParameterValues("items");
            
            if (selectedItemIds != null && customerName != null) {
                List<MenuItem> selectedItems = new ArrayList<>();
                List<MenuItem> menu = canteenService.getMenu();
                
                for (String idStr : selectedItemIds) {
                    int id = Integer.parseInt(idStr);
                    menu.stream()
                        .filter(m -> m.getId() == id)
                        .findFirst()
                        .ifPresent(selectedItems::add);
                }
                
                Order order = canteenService.placeOrder(selectedItems, customerName);
                resp.sendRedirect(req.getContextPath() + "/orders.jsp?newOrder=" + order.getId());
            } else {
                resp.sendRedirect(req.getContextPath() + "/canteen/");
            }
        }
    }
}
