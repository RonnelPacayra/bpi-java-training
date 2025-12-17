package m3_activity3;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class M3_Activity3 {

	private final Map<String, Double> products = new HashMap<>();

    public static void main(String[] args) {
    	M3_Activity3 app = new M3_Activity3();
        app.seedInitialProducts();   // 5 initial records
        app.run();                   // menu loop
    }

    /** Seed the map with 5 initial products (name -> price). */
    private void seedInitialProducts() {
        products.put("Laptop", 50000.0);
        products.put("Monitor", 7000.0);
        products.put("Mouse", 500.0);
        products.put("Keyboard", 1000.0);
        products.put("Printer", 6000.0);
    }

    /** Main menu loop. */
    private void run() {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1 -> searchProduct(scanner);
                case 2 -> addProduct(scanner);
                case 3 -> printAllProducts();
                case 4 -> findCheapestProduct();
                case 5 -> exitProgram();
                default -> System.out.println("Invalid choice. Please select 1-5.");
            }

            System.out.println(); // spacing between cycles
        } while (choice != 5);

        scanner.close();
    }

    /** Menu text. */
    private void printMenu() {
        System.out.println("1. Search a product");
        System.out.println("2. Add a product");
        System.out.println("3. Print all products and prices");
        System.out.println("4. Find the cheapest product");
        System.out.println("5. Exit");
    }

    /** Option 1: Search a product by name. */
    private void searchProduct(Scanner scanner) {
        System.out.print("Enter product name to search: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }

        Double price = products.get(name);
        if (price != null) {
            System.out.printf("Product found! Price: %.0f%n", price);
        } else {
            System.out.println("Product not found!");
        }
    }

    /** Option 2: Add a product (validates price and handles duplicates). */
    private void addProduct(Scanner scanner) {
        System.out.print("Enter product name to add: ");
        String name = scanner.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Product name cannot be empty.");
            return;
        }

        // If product already exists, inform user (overwrite only if they confirm, but here we keep simple: overwrite)
        if (products.containsKey(name)) {
            System.out.println("Product already exists. The price will be updated.");
        }

        double price = readDouble(scanner, "Enter price: ", 0.0);
        products.put(name, price);
        System.out.println("Product added: " + name);
    }

    /** Option 3: Print all products and prices + total count. */
    private void printAllProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("All products and prices:");
        // Keep output close to sample (no decimals unless needed)
        for (Map.Entry<String, Double> entry : products.entrySet()) {
            System.out.printf("%s - %.0f%n", entry.getKey(), entry.getValue());
        }
        System.out.printf("Total products: %d%n", products.size());
    }

    /** Option 4: Find the cheapest product. */
    private void findCheapestProduct() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        String cheapestName = null;
        double cheapestPrice = Double.MAX_VALUE;

        for (Map.Entry<String, Double> entry : products.entrySet()) {
            if (entry.getValue() < cheapestPrice) {
                cheapestPrice = entry.getValue();
                cheapestName = entry.getKey();
            }
        }

        System.out.printf("Cheapest product: %s - %.0f%n", cheapestName, cheapestPrice);
    }

    /** Option 5: Exit. */
    private void exitProgram() {
        System.out.println("Exiting...");
    }

    // ---------- Input helpers ----------

    /** Read an integer with prompt and basic validation. */
    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    /**
     * Read a double with prompt and ensure it's >= min.
     * Example: min=0 enforces non-negative price input.
     */
    private double readDouble(Scanner scanner, String prompt, double min) {
               while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value < min) {
                    System.out.printf("Value must be >= %.0f.%n", min);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number (e.g., 200 or 200.00).");
            }
        }
    }

}


