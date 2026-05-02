# Coffee Shop App (MVC Servlet & JSP)

This is a classic MVC web application built with **Java Servlets** and **JavaServer Pages (JSP)**.

## Project Structure
We utilize a standard Maven project layout that matches the MVC pattern.

```
coffee-shop-app/
├── pom.xml
└── src
    └── main
        ├── java
        │   ├── controller
        │   │   ├── CoffeeShopController.java
        │   │   └── OrderController.java
        │   ├── model
        │   │   ├── Coffee.java
        │   │   └── Order.java
        │   └── service
        │       └── CoffeeShopService.java
        └── webapp
            └── WEB-INF
                ├── views
                │   ├── index.jsp
                │   └── orders.jsp
                └── web.xml
```

## How to Build and Run
1. **Compile & Package**: Inside the `coffee-shop-app` directory, run:
   ```bash
   mvn clean package
   ```
   This will generate a WAR file in `target/coffee-shop-app-1.0-SNAPSHOT.war`.

2. **Deploy**:
   Move the generated `.war` file to your Tomcat `webapps/` directory. (If you want the base URL to just be `/coffee-shop-app`, you can rename it to `coffee-shop-app.war`).

3. **Run Application**:
   Start Tomcat and open a web browser to:
   `http://localhost:8080/coffee-shop-app/coffeeshop`
