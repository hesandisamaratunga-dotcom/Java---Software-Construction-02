package lab3.task2;

/* Task 2: abstract base class.
   abstract = "only a plan"
   abstract class  = you can't write "new Vehicle(...)", only new Car/Motorcycle/Truck.
   abstract method = no body here; every subclass MUST implement it. */

public abstract class Vehicle {

    protected static final int CURRENT_YEAR = 2026;

    //protected fields: only family can see
    protected String brand;
    protected String model;
    protected int year;

    //constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    //Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public int getAge() {
        return CURRENT_YEAR - year;
    }

    // Normal method: the subclasses can override it and add their own information
    public void displayInfo() {
        System.out.println(year + " " + brand + " " + model + " (age " + getAge() + ")");
    }

    // Abstract method: each vehicle type calculates its cost differently
    public abstract double calculateMaintenanceCost();
}
