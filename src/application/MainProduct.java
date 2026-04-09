package application;
import entities.Product;

import java.util.Locale;
import java.util.Scanner;

public class MainProduct {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter product data: ");
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();


        Product product = new Product(name, price);

        product.setName("Computer");
        System.out.println("Uptade name: " + product.getName());
        product.setPrice(1200);
        System.out.println("Uptade price: " + product.getPrice());

        System.out.println();
        System.out.println("Product Data: " + product);

        System.out.println();

        System.out.println("Enter the number of products to be added in stock: ");
        int quantity = sc.nextInt();
        product.addProducts(quantity);

        System.out.println();
        System.out.println("Uptade Data: " + product);

        System.out.println("Enter the number of products to be removed in stock: ");
        int quantity2 = sc.nextInt();
        product.removeProducts(quantity2);

        System.out.println();
        System.out.println("Uptade Data: " + product);

        sc.close();
    }

}