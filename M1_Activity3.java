package m1_activity3;

import java.util.Scanner;

public class M1_Activity3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter first integer: ");
		int x = input.nextInt();
		
		System.out.print("Enter second integer: ");
		int y = input.nextInt();

		int s = sum(x, y);
        int d = difference(x, y);
        int p = product(x, y);
        
        System.out.println("Sum: " + s);
        System.out.println("Difference: " + d);
        System.out.println("Product: " + p);

        input.close();

	}
	
	static int sum(int a, int b) { 
        return a + b; 
    }

    static int difference(int a, int b) { 
        return a - b; 
    }

    static int product(int a, int b) { 
        return a * b; 
    }

}
