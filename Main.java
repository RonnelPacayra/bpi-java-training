package m2_activity3;

public class Main {

	public static void main(String[] args) {

	// 5) Instantiate two cars:
		
	//    - No Arguments
	Car car1 = new Car();
	
	// 6) Assign values using setters
	car1.setBrand("Honda");
	car1.setModel("Civic SIR");
	car1.setYear(2000);
	
	// Display info of car1
	car1.displayInfo();
	
	//    - Using Parameterized Constructor
	Car car2 = new Car("Toyota", "Land Cruiser", 2025);
	
	// Display info of car1
	car2.displayInfo();

	}

}
