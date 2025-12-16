package m3_activity2;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class M3_Activity2 {

	public static void main(String[] args) {

		// 1. Create a HashSet of Products with 5 initial data
        Set<String> products = new HashSet<>();
        products.add("Laptop");
        products.add("Mouse");
        products.add("Keyboard");
        products.add("Monitor");
        products.add("Printer");

        Scanner scanner = new Scanner(System.in);
        int choice;

        // 2. Display the menu repeatedly until the user chooses to exit
        do {
            System.out.println("\nSelect an option:");
            System.out.println("1. Search a product");
            System.out.println("2. Add a product");
            System.out.println("3. Print all products and count");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    // Search a product
                    System.out.print("Enter product name to search: ");
                    String searchProduct = scanner.nextLine();
                    boolean found = false;
                    for (String product : products) {
                        if (product.equalsIgnoreCase(searchProduct)) {
                            found = true;
                            break;
                        }
                    }
                    if (found) {
                        System.out.println("Product found: " + searchProduct);
                    } else {
                        System.out.println("Product not found");
                    }
                    break;

                case 2:
                    // Add a product
                    System.out.print("Enter product name to add: ");
                    String newProduct = scanner.nextLine();
                    if (products.add(newProduct)) {
                        System.out.println("Product added: " + newProduct);
                    } else {
                        System.out.println("Product already exists.");
                    }
                    break;

                case 3:
                    // Print all products and count
                    System.out.println("\nAll products:");
                    for (String product : products) {
                                               System.out.println(product);
                    }
                    System.out.println("Total unique products: " + products.size());
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 4);

        scanner.close();
    }

	}

