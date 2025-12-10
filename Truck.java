package m2_activity6;

public class Truck extends Vehicle implements Refuelable {

	public Truck(String brand) {
        super(6, brand); // example: a 6-wheel truck
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " truck engine roars to life!");
    }

    @Override
    public void refuel() {
        System.out.println(getBrand() + " truck refueled with diesel.");
    }

}
