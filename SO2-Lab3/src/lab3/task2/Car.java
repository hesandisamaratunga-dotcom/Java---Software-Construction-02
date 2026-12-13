package lab3.task2;

public class Car extends Vehicle {

    private int numberOfDoors;

    public Car(String brand, String model, int year, int numberOfDoors) {
        super(brand, model, year);              // Vehicle sets brand, model, year
        this.numberOfDoors = numberOfDoors;     // Car only sets what is new
    }

    public int getNumberOfDoors() {
        return numberOfDoors;
    }

    @Override
    public void displayInfo() {
        System.out.print("Car:        ");
        super.displayInfo();                    // reuse the Vehicle version ...
        System.out.println("            Doors: " + numberOfDoors);   // ... and add to it
    }

    @Override
    public double calculateMaintenanceCost() {
        return 300 + getAge() * 150.0;          // base cost + 150 per year of age
    }
}
