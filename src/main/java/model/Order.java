package model;

public class Order {
    private int id;
    private String coffeeType;
    private String status;

    public Order(int id, String coffeeType, String status) {
        this.id = id;
        this.coffeeType = coffeeType;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCoffeeType() {
        return coffeeType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
