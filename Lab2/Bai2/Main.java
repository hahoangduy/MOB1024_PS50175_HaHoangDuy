package Bai2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("P001", "Apple", 1.5, ProductCategory.FOOD));
        products.add(new Product("P002", "Laptop", 1200.0, ProductCategory.ELECTRONICS));
        products.add(new Product("P003", "T-shirt", 20.0, ProductCategory.CLOTHING));
        products.add(new Product("P004", "Banana", 1.0, ProductCategory.FOOD));
        products.add(new Product("P005", "Headphones", 150.0, ProductCategory.ELECTRONICS));
        products.add(new Product("P006", "Jeans", 40.0, ProductCategory.CLOTHING));
        products.add(new Product("P007", "Orange", 1.2, ProductCategory.FOOD));
        products.add(new Product("P008", "Smartphone", 800.0, ProductCategory.ELECTRONICS));

        System.out.println("List of Products:");
        for (Product product : products) {
            System.out.println(product);
        }

        Map<ProductCategory, Integer> productsByCategory = new HashMap<>();
        for (Product product : products) {
            ProductCategory category = product.getCategory();
            productsByCategory.put(category, productsByCategory.getOrDefault(category, 0) + 1);
        }

        System.out.println("\nProducts by Category:");
        for (Map.Entry<ProductCategory, Integer> entry : productsByCategory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        Map<ProductCategory, Double> totalPriceByCategory = new HashMap<>();
        for (Product product : products) {
            ProductCategory category = product.getCategory();
            totalPriceByCategory.put(category, totalPriceByCategory.getOrDefault(category, 0.0) + product.getPrice());
        }

        System.out.println("\nTotal Price by Category:");
        for (Map.Entry<ProductCategory, Double> entry : totalPriceByCategory.entrySet()) {
            System.out.println(entry.getKey() + ": $" + String.format("%.2f", entry.getValue()));
        }
    }
}
