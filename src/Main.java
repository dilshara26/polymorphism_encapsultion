
import Abstracts.Product;
import Classes.DigitalProduct;
import Classes.PhysicalProduct;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        // -------------------------
        // 1️⃣ Create product objects
        // -------------------------
        PhysicalProduct laptop = new PhysicalProduct(
                "P1001", "Laptop", 200000, 2.5);

        DigitalProduct ebook = new DigitalProduct(
                "D2001", "Java Mastery eBook", 5000, "https://store.example.com/java-ebook");
        DigitalProduct windowsCrack = new DigitalProduct(
                "D21001", "Windows11", 5000, "https://store.example.com/java-ebook","4444");

        // -------------------------
        // 2️⃣ Access subclass-specific methods
        // -------------------------

        System.out.println(ebook.getId());



//        // Store both product types in the same list of Product
//        List<Product> products = new ArrayList<>();
//        products.add(laptop);
//        products.add(ebook);
//        products.add(windowsCrack);
//
//        // Each finalPrice() call dynamically binds to the subclass implementation
//        for (Product p : products) {
//            System.out.println(p.toString() + " → Final Price: Rs. " + p.finalPrice());
//        }
//
//
//        // -------------------------
//        // 5️⃣ Prepare for encapsulation (future exercise)
//        // -------------------------
//        // Later, you'll make fields private and access through getters.
//        // For example:
//        // System.out.println(laptop.getBasePrice());
//        // laptop.setBasePrice(-1000);  <-- should throw validation error when encapsulated
//
//        // -------------------------
//        // 6️⃣ Additional exercise idea
//        // -------------------------
//        // Create a function that calculates total cart cost:
//        double total = calculateTotal(products);
//        System.out.println("\nCart Total: Rs. " + total);
    }

    // Helper method to demonstrate reusability and polymorphism
    public static double calculateTotal(List<Product> products) {
        double sum = 0;
        for (Product p : products) {
            sum += p.finalPrice();
        }
        return sum;
    }
}
