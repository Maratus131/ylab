package org.example.repository;

import org.example.model.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {
    private final List<Product> products = new ArrayList<>();
    public void addProduct(Product product) {
        products.add(product);
    }

    public List<Product> findAll() {
        return new ArrayList<>(products);
    }

    public Optional<Product> findByName(String name) {
        return products.stream()
                .filter(product -> product.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public void deleteProduct(Product product) {
        products.remove(product);
    }

    public List<Product> filter(String category, String brand) {
        return products.stream()
                .filter(p -> category.isBlank() || p.getCategory().equalsIgnoreCase(category))
                .filter(p -> brand.isBlank() || p.getBrand().equalsIgnoreCase(brand))
                .toList();
    }
}
