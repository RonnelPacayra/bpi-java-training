package m3_activity1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class M3_Activity1 {

	public static void main(String[] args) {
	

		// 1. Create a List of Products with 5 records
		        List<String> products = new ArrayList<>();
		        products.add("Laptop");
		        products.add("Mouse");
		        products.add("Keyboard");
		        products.add("Monitor");
		        products.add("Printer");

		        // 2. Print all products
		        System.out.println("All products:");
		        printProducts(products);

		        // 3. Add a new product (Webcam) and remove one product (Mouse)
		        products.remove("Mouse");
		        products.add("Webcam");

		        System.out.println("\nAfter adding and removing products:");
		        printProducts(products);

		        // 4. Find a product by name using traditional for-loop
		        Scanner scanner = new Scanner(System.in);
		        System.out.print("\nEnter product name to search: ");
		        String searchProduct = scanner.nextLine();

		        boolean found = false;
		        for (int i = 0; i < products.size(); i++) {
		            if (products.get(i).equalsIgnoreCase(searchProduct)) {
		                found = true;
		                break;
		            }
		        }

		        if (found) {
		            System.out.println("Product found: " + searchProduct);
		        } else {
		            System.out.println("Product not found");
		        }

		        scanner.close();
		    }

		    private static void printProducts(List<String> products) {
		        for (int i = 0; i < products.size(); i++) {
		            System.out.println((i + 1) + ". " + products.get(i));
		        }
		    }

	}
		    
