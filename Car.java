package m2_activity3;

public class Car {
    // 2) Attributes
    private String brand;
    private String model;
    private int year;

    // 4) No-args constructor
    public Car() {
        this.brand = "";
        this.model = "";
        this.year = 0;
    }

    // 4) Parameterized constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    // Getters and Setters
    public String getBrand() { 
    	return brand; 
    }
    public void setBrand(String brand) {
    	this.brand = brand; 
    }

    public String getModel() {
    	return model; 
    }
    public void setModel(String model) {
    	this.model = model; 
    }

    public int getYear() { 
    	return year; 
    }
    public void setYear(int year) {
    	this.year = year; 
    }

    // 3) Display info
    public void displayInfo() {
        System.out.println("Brand: " + getBrand()
                + ", Model: " + getModel()
                + ", Year: " + getYear());
    }

}
