package m1_activity2;

import java.util.Scanner;

public class M1_Activity2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner input = new Scanner(System.in);

		System.out.print("Enter your age: ");
		String ageText = input.nextLine();
	
		int ageInt = Integer.parseInt(ageText);
		
		//double ageDouble = Double.parseDouble(ageText);
		double ageDouble = ageInt;
		
        System.out.println("Your age as int: " + ageInt);
        System.out.println("Your age as double: " + ageDouble);
        
        input.close();
		
	}

}
