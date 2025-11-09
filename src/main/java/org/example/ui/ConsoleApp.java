package org.example.ui;

import org.example.model.User;
import org.example.repository.ProductRepository;
import org.example.service.AuditService;
import org.example.service.ProductService;
import org.example.service.UserService;

import java.util.Scanner;

public class ConsoleApp {
    private final Scanner scanner = new Scanner(System.in);
    private final ProductRepository productRepository = new ProductRepository();
    private final AuditService auditService = new AuditService();
    private final UserService userService = new UserService();
    private User currentUser;

    public void start() {
        System.out.println("=== Product Catalog Service ===");
        while (true) {
            if (currentUser == null) showLoginMenu();
            else showMainMenu();
        }
    }

    private void showLoginMenu() {
        System.out.println("\n1) Логин");
        System.out.println("2) Выход");
        System.out.print("> ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> login();
            case "2" -> exitProgram();
            default -> System.out.println("Неверный выбор");
        }
    }

    private void login() {
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();

        User user = userService.login(username, password);
        if (user == null) {
            System.out.println("Недействительные учетные данные!");
            auditService.record(username, "Не удалось войти");
            return;
        }

        currentUser = user;
        auditService.record(username, "Вход успешный");
        System.out.println("Добро пожаловать, " + currentUser.getUsername() +
                " (" + currentUser.getRole() + ")");
    }

    private void showMainMenu() {
        ProductService productService = new ProductService(
                productRepository,
                auditService,
                currentUser.getUsername()
        );

        System.out.println("\n=== Main Menu ===");
        System.out.println("""
            1) Add product
            2) List all products
            3) Filter by category/brand
            4) Edit product
            5) Delete product
            6) Show audit log
            7) Logout
            8) Exit
        """);
        System.out.print("> ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1" -> addProduct(productService);
            case "2" -> productService.listAll();
            case "3" -> filterProducts(productService);
            case "4" -> {
                if (isAdmin()) editProduct(productService);
                else System.out.println("Доступ запрещен: только администратор может редактировать продукты.");
            }
            case "5" -> {
                if (isAdmin()) deleteProduct(productService);
                else System.out.println("Доступ запрещен: только администратор может удалять продукты.");
            }
            case "6" -> auditService.showAll();
            case "7" -> logout();
            case "8" -> exitProgram();
            default -> System.out.println("Неверный выбор");
        }
    }

    private void addProduct(ProductService service) {
        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Категория: ");
        String category = scanner.nextLine();
        System.out.print("Бренд: ");
        String brand = scanner.nextLine();
        System.out.print("Цена: ");
        double price = Double.parseDouble(scanner.nextLine());
        System.out.print("Описание: ");
        String description = scanner.nextLine();

        service.addProduct(name, category, brand, price, description);
        System.out.println("Продукт успешно добавлен!");
    }

    private void editProduct(ProductService service) {
        System.out.print("Введите продукт для изменения: ");
        String oldName = scanner.nextLine();

        System.out.print("Новое имя: ");
        String newName = scanner.nextLine();
        System.out.print("Новая категория: ");
        String newCategory = scanner.nextLine();
        System.out.print("Новый бренд: ");
        String newBrand = scanner.nextLine();
        System.out.print("Новая цена: ");
        double newPrice = Double.parseDouble(scanner.nextLine());

        service.editProduct(oldName, newName, newCategory, newBrand, newPrice);
    }

    private void deleteProduct(ProductService service) {
        System.out.print("Введите продукт для удаления: ");
        String name = scanner.nextLine();
        service.deleteProduct(name);
    }

    private void filterProducts(ProductService service) {
        System.out.print("Категория (пусто = нет): ");
        String category = scanner.nextLine();
        System.out.print("Бренд (пусто = нет): ");
        String brand = scanner.nextLine();
        service.filter(category, brand);
    }

    private boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(currentUser.getRole());
    }

    private void logout() {
        auditService.record(currentUser.getUsername(), "Выход");
        currentUser = null;
        System.out.println("Вы вышли из системы.");
    }

    private void exitProgram() {
        System.out.println("До свидания!");
        System.exit(0);
    }
}
