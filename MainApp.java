package m2_activity6;

public class MainApp {

	public static void main(String[] args) {

		Car car = new Car("Toyota");
        Truck truck = new Truck("Isuzu");

        System.out.println("=== CAR ===");
        System.out.println(car);
        car.startEngine();
        car.refuel();

        System.out.println("\n=== TRUCK ===");
        System.out.println(truck);
        truck.startEngine();
        truck.refuel();

        System.out.println("\n=== DESTROY VEHICLES ===");
        destroyVehicle(car);
        destroyVehicle(truck);
    }

    public static void destroyVehicle(Vehicle vehicle) {
        vehicle.destroy();

	}

}
