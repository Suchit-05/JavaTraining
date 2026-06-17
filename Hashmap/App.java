package Hashmap;
import java.util.*;
public class App {
   public static void main(String[] args) {
    Map<Integer, Product> products = new HashMap<>();

    products.put(1, new Product(1, "Laptop", 999.99));
    products.put(2, new Product(2, "Smartphone", 499.99));
    products.put(3, new Product(3, "Tablet", 299.99));

    for (Map.Entry<Integer, Product> entry : products.entrySet()) {
        System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
    }
        
   }
}


