<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>The Menu | Smart Canteen</title>
    <link rel="stylesheet" href="../css/style.css">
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
        <h1 class="section-title">The Culinary Collection</h1>
        
        <form action="placeOrder" method="post">
            <div class="form-group">
                <input type="text" name="customerName" class="form-input" placeholder="What's your name, gourmet?" required>
                <button type="submit" class="btn btn-primary">Confirm Selection</button>
            </div>

            <div class="menu-grid">
                <c:forEach var="item" items="${menu}">
                    <div class="card">
                        <div class="card-img">
                            <c:choose>
                                <c:when test="${not empty item.imageUrl}">
                                    <img src="../${item.imageUrl}" alt="${item.name}">
                                </c:when>
                                <c:otherwise>
                                    <div style="height: 100%; display: flex; align-items: center; justify-content: center; background: #1e293b;">
                                        <span style="font-size: 3rem;">🍽️</span>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                        <div class="card-content">
                            <div class="card-title">${item.name}</div>
                            <div class="card-desc">${item.description}</div>
                            <div class="card-footer">
                                <span class="price">₹${item.price}</span>
                                <label style="display: flex; align-items: center; gap: 0.8rem; cursor: pointer; color: white; font-weight: 600;">
                                    <input type="checkbox" name="items" value="${item.id}" style="accent-color: var(--primary); width: 1.2rem; height: 1.2rem;"> 
                                    <span>Select</span>
                                </label>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </form>
    </main>
</body>
</html>
