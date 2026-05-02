<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Coffee Shop</title>
    <style>
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f4ece1; color: #3e2723; padding: 20px; }
        h1 { color: #4e342e; text-align: center; }
        .container { max-width: 600px; margin: 0 auto; background: #fff; padding: 30px; border-radius: 8px; box-shadow: 0 4px 8px rgba(0,0,0,0.1); }
        form { display: flex; flex-direction: column; gap: 15px; margin-top: 20px; }
        label { font-weight: bold; }
        select { padding: 10px; border-radius: 4px; border: 1px solid #ccc; font-size: 16px; }
        input[type="submit"] { background-color: #5d4037; color: white; border: none; padding: 12px; cursor: pointer; border-radius: 4px; font-size: 16px; transition: background 0.3s; }
        input[type="submit"]:hover { background-color: #3e2723; }
        .links { display: block; text-align: center; margin-top: 20px; color: #5d4037; text-decoration: none; font-weight: bold; }
        .links:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="container">
    <h1>Welcome to the Coffee Shop</h1>
    <form action="${pageContext.request.contextPath}/coffeeshop" method="post">
        <label for="coffeeType">Choose your coffee:</label>
        <select name="coffeeType" id="coffeeType">
            <c:forEach var="coffee" items="${coffees}">
                <option value="${coffee.type}">${coffee.type} - $${coffee.price}</option>
            </c:forEach>
        </select>
        <input type="submit" value="Order">
    </form>
    <a class="links" href="${pageContext.request.contextPath}/coffeeshop/orders">View Orders</a>
</div>
</body>
</html>
