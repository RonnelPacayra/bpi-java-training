package m1_activity5;

import java.util.Scanner;

public class M1_Activity5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);
		
		int sum = 0;

        // Loop from 1 to 50
        for (int i = 1; i <= 50; i++) {
            sum += i; // Add each number to sum
        }

        // Print the result
        System.out.println("Sum = " + sum);
        
        input.close();

	}

}
