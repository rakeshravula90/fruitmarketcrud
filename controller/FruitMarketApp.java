package com.controller;

import com.model.Fruit;
import com.service.FruitService;
import com.service.FruitServiceImpl;

import java.util.Scanner;

public class FruitMarketApp {
    private static final FruitService service = new FruitServiceImpl();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n🍏 Fruit Market Menu");
            System.out.println("1. Add Fruit");
            System.out.println("2. View All Fruits");
            System.out.println("3. Update Fruit");
            System.out.println("4. Delete Fruit");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> addFruit();
                case 2 -> viewAll();
                case 3 -> updateFruit();
                case 4 -> deleteFruit();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 5);
    }

    private static void addFruit() {
        sc.nextLine();
        System.out.print("Enter fruit name: ");
        String name = sc.nextLine();
        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();
        service.addFruit(new Fruit(quantity, name, price, quantity));
        System.out.println("Fruit added successfully!");
    }

    private static void viewAll() {
        service.getAllFruits().forEach(System.out::println);
    }

    private static void updateFruit() {
        System.out.print("Enter fruit ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        Fruit existing = service.getFruitById(id);
        if (existing == null) {
            System.out.println("Fruit not found.");
            return;
        }
        System.out.print("Enter new name: ");
        String name = sc.nextLine();
        System.out.print("Enter new price: ");
        double price = sc.nextDouble();
        System.out.print("Enter new quantity: ");
        int quantity = sc.nextInt();
        service.updateFruit(new Fruit(id, name, price, quantity));
        System.out.println("Updated successfully!");
    }
    private static void deleteFruit() {
        System.out.print("Enter fruit ID to delete: ");
        int id = sc.nextInt();
        service.deleteFruit(id);
        System.out.println("Deleted successfully.");
    }
}
    
