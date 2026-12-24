/*Q8. Product Analysis System Using Stream API.
    Create a Product class containing product ID, product name, category, price and quantity.
    Create a list of at least 15 products.
    Using Stream API, perform the following operations:
    Find all products having price greater than ₹5,000.
    Filter products belonging to the Electronics category.
    Sort products by price in descending order.
    Find the most expensive product.
    Find the average price of products.
    Find the top three most expensive products.*/

import java.util.*;
import java.util.stream.*;

class Product {

    int id;
    String name;
    String category;
    double price;
    int quantity;

    Product(int id, String name, String category,
            double price, int quantity) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
    }

    public String toString() {

        return id + " " + name + " " + category + " " + price + " " + quantity;
    }
}

class ProducrtMain {

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(

            new Product(1, "Laptop", "Electronics", 55000, 10),
            new Product(2, "Mobile", "Electronics", 25000, 20),
            new Product(3, "TV", "Electronics", 45000, 5),
            new Product(4, "Shoes", "Fashion", 3000, 15),
            new Product(5, "Watch", "Fashion", 6000, 8),
            new Product(6, "Table", "Furniture", 8000, 4),
            new Product(7, "Chair", "Furniture", 4000, 12),
            new Product(8, "Headphones", "Electronics", 7000, 25),
            new Product(9, "Bag", "Fashion", 2000, 30),
            new Product(10, "Fridge", "Electronics", 35000, 6)
            
        );

        System.out.println("Products above 5000:");

        products.stream()
                .filter(p -> p.price > 5000)
                .forEach(System.out::println);


        System.out.println("\nElectronics Products:");

        products.stream()
                .filter(p -> p.category.equals("Electronics"))
                .forEach(System.out::println);



        System.out.println("\nProducts in Descending Order:");

        products.stream()
                .sorted((p1, p2) ->
                        Double.compare(p2.price, p1.price))
                .forEach(System.out::println);


        System.out.println("\nMost Expensive Product:");

        products.stream()
                .max(Comparator.comparingDouble(p -> p.price))
                .ifPresent(System.out::println);



        double average = products.stream()
                .mapToDouble(p -> p.price)
                .average()
                .orElse(0);

        System.out.println("\nAverage Price: " + average);



        System.out.println("\nTop 3 Expensive Products:");

        products.stream()
                .sorted((p1, p2) ->
                        Double.compare(p2.price, p1.price))
                .limit(3)
                .forEach(System.out::println);
    }
}
