package org.example.service;

import org.example.model.Product;
import org.example.repository.ProductRepository;

import java.util.List;

public class ProductService {
    private final ProductRepository repo;
    private final AuditService audit;
    private final String currentUser;

    public ProductService(ProductRepository repo, AuditService audit, String currentUser) {
        this.repo = repo;
        this.audit = audit;
        this.currentUser = currentUser;
    }

    public void addProduct(String name, String cat, String brand, double price, String description) {
        repo.addProduct(new Product(name, cat, brand, price, description));
        audit.record(currentUser, "Добавлен продукто: " + name);
    }

    public void editProduct(String name, String newName, String newCat, String newBrand, double newPrice) {
        repo.findByName(name).ifPresentOrElse(p -> {
            p.setName(newName);
            p.setCategory(newCat);
            p.setBrand(newBrand);
            p.setPrice(newPrice);
            audit.record(currentUser, "Изменен продукт: " + name);
        }, () -> System.out.println("Не найден."));
    }

    public void deleteProduct(String name) {
        repo.findByName(name).ifPresentOrElse(p -> {
            repo.deleteProduct(p);
            audit.record(currentUser, "Продукт удален: " + name);
        }, () -> System.out.println("Не найден."));
    }

    public void listAll() {
        repo.findAll().forEach(System.out::println);
        audit.record(currentUser, "Перечисленные продукты");
    }

    public void filter(String cat, String brand) {
        repo.filter(cat, brand).forEach(System.out::println);
        audit.record(currentUser, "Фильтр: " + cat + "/" + brand);
    }
}
