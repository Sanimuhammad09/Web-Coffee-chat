<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Orders</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4ece1; color: #3e2723; padding: 20px; }
        h1 { color: #4e342e; text-align: center; }
        .container { max-width: 800px; margin: 0 auto; background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px; text-align: left; border-bottom: 1px solid #ddd; }
        th { background-color: #5d4037; color: white; }
        tr:hover { background-color: #f5f5f5; }
        .status-badge { background-color: #ff9800; color: white; padding: 4px 8px; border-radius: 4px; font-size: 14px; }
        .links { display: block; text-align: center; margin-top: 20px; color: #5d4037; text-decoration: none; font-weight: bold; }
        .links:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="container">
    <h1>Current Orders</h1>
    <table>
        <tr>
            <th>Order ID</th>
            <th>Coffee Type</th>
            <th>Status</th>
        </tr>
        <c:forEach var="order" items="${orders}">
            <tr>
                <td>#${order.id}</td>
                <td>${order.coffeeType}</td>
                <td><span class="status-badge">${order.status}</span></td>
            </tr>
        </c:forEach>
    </table>
    <a class="links" href="${pageContext.request.contextPath}/coffeeshop">Back to Coffee Shop</a>
</div>
</body>
</html>
