package org.example.model;

import java.util.Objects;
import java.util.UUID;

public class Product {
    private final String id;
    private String name;
    private String category;
    private String brand;
    private double price;
    private String description;

    public Product(String name, String category, String brand, double price, String description) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.description = description;
    }

    public Product(String id, String name, String category, String brand, double price, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.description = description;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }

    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setPrice(double price) { this.price = price; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return String.format("""
            ----------------------------
            ID: %s
            Имя: %s
            Категория: %s
            Бренд: %s
            Цена: %.2f
            Описание: %s
            """,
                id, name, category, brand, price, description);
    }

}
