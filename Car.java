package m2_activity6;

public class Car extends Vehicle implements Refuelable {

	public Car(String brand) {
        super(4, brand);
    }

    @Override
    public void startEngine() {
        System.out.println(getBrand() + " car engine starts with a smooth purr.");
    }

    @Override
    public void refuel() {
        System.out.println(getBrand() + " car refueled with gasoline.");
    }


}
