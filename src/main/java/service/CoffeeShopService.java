package service;

import model.Coffee;
import model.Order;

import java.util.ArrayList;
import java.util.List;

public class CoffeeShopService {
    private List<Coffee> coffees;
    private List<Order> orders;
    private int orderIdCounter;

    public CoffeeShopService() {
        coffees = new ArrayList<>();
        orders = new ArrayList<>();
        orderIdCounter = 1;

        coffees.add(new Coffee("Espresso", 2.50));
        coffees.add(new Coffee("Latte", 3.50));
        coffees.add(new Coffee("Cappuccino", 4.00));
        coffees.add(new Coffee("Americano", 2.00));
        coffees.add(new Coffee("Mocha", 4.50));
    }

    public List<Coffee> getCoffees() {
        return coffees;
    }

    public void placeOrder(String coffeeType) {
        Order order = new Order(orderIdCounter++, coffeeType, "Pending");
        orders.add(order);
    }

    public List<Order> getOrders() {
        return orders;
    }
}
