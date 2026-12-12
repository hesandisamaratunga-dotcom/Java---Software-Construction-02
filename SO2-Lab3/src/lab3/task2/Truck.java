package lab3.task2;

public class Truck extends Vehicle {

    private double cargoCapacity;               // in kg

    public Truck(String brand, String model, int year, double cargoCapacity) {
        super(brand, model, year);
        this.cargoCapacity = cargoCapacity;
    }

    public double getCargoCapacity() { return cargoCapacity; }

    @Override
    public void displayInfo() {
        System.out.print("Truck:      ");
        super.displayInfo();
        System.out.println("            Cargo capacity: " + cargoCapacity + " kg");
    }

    @Override
    public double calculateMaintenanceCost() {
        return 500 + getAge() * 250.0 + cargoCapacity * 0.5;   // heavy vehicle: highest cost
    }
}
