package com.objects_and_classes.constructors;

// Product class
class Product {
    // Fields (properties)
    private String name;
    private double price;
    private double taxRate;

    // Constructor
    public Product(String name, double price, double taxRate) {
        this.name = name;
        this.price = price;
        this.taxRate = taxRate;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        if (taxRate >= 0 && taxRate <= 1) {
            this.taxRate = taxRate;
        }
    }

    // toString method
    @Override
    public String toString() {
        return String.format("Product{name='%s', price=$%.2f, taxRate=%.2f%%}",
                name, price, taxRate * 100);
    }
}