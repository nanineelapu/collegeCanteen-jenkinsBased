<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Live Tracking | Smart Canteen</title>
    <link rel="stylesheet" href="../css/style.css">
    <meta http-equiv="refresh" content="5">
</head>
<body>
    <header>
        <nav>
            <a href="../index.jsp" class="logo">SMART<span>CANTEEN</span></a>
            <div class="nav-links">
                <a href="../canteen/">The Menu</a>
                <a href="../canteen/orders">Live Tracking</a>
            </div>
        </nav>
    </header>

    <main class="container">
        <div style="display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 2rem;">
            <h1 class="section-title" style="margin-bottom: 0; text-align: left;">Kitchen Dispatch</h1>
            <p style="color: var(--text-dim); font-size: 0.8rem; letter-spacing: 2px; text-transform: uppercase;">
                Live Sync <span style="display: inline-block; width: 8px; height: 8px; background: var(--accent); border-radius: 50%; margin-left: 5px; box-shadow: 0 0 10px var(--accent);"></span>
            </p>
        </div>

        <c:if test="${not empty param.newOrder}">
            <div style="background: rgba(16, 185, 129, 0.1); border: 1px solid rgba(16, 185, 129, 0.3); color: #10b981; padding: 1.5rem; border-radius: 1rem; margin-bottom: 3rem; text-align: center; backdrop-filter: blur(10px);">
                ✨ Your order <span style="font-weight: 800; color: white;">#${param.newOrder}</span> has been broadcasted to the kitchen!
            </div>
        </c:if>

        <table class="order-table">
            <thead>
                <tr>
                    <th>Ref ID</th>
                    <th>Patron</th>
                    <th>Selection</th>
                    <th>Valuation</th>
                    <th>Dispatch Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="order" items="${orders}">
                    <tr>
                        <td style="font-weight: 700; color: white;">#${order.id}</td>
                        <td>${order.customerName}</td>
                        <td style="color: var(--text-dim);">
                            <c:forEach var="item" items="${order.items}" varStatus="loop">
                                ${item.name}${!loop.last ? ' • ' : ''}
                            </c:forEach>
                        </td>
                        <td style="font-weight: 600;">₹${order.totalAmount}</td>
                        <td>
                            <c:choose>
                                <c:when test="${order.status == 'PENDING'}">
                                    <span class="status-badge status-pending">In Queue</span>
                                </c:when>
                                <c:when test="${order.status == 'PREPARING'}">
                                    <span class="status-badge status-preparing">In Prep</span>
                                </c:when>
                                <c:when test="${order.status == 'READY'}">
                                    <span class="status-badge status-ready">Dispatched</span>
                                </c:when>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty orders}">
                    <tr>
                        <td colspan="5" style="text-align: center; color: var(--text-dim); padding: 5rem; font-style: italic;">
                            The kitchen is currently silent. Place an order to see the magic happen.
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
    </main>
</body>
</html>
