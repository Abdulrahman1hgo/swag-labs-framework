package model;

public class Product {

    private final String name;
    private final double price;

    public Product(String name, double price) {

        if (name.isEmpty()) {
            throw new IllegalArgumentException("name is empty");
        }
        if (price < 0) {
            throw new IllegalArgumentException("price is below 0");
        }

        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("%s ($%.2f)", name, price);
    }
}
