package lab3.task2;

public class Motorcycle extends Vehicle {

    private int engineCC;                       // engine size in cc (cubic centimetres)

    public Motorcycle(String brand, String model, int year, int engineCC) {
        super(brand, model, year);
        this.engineCC = engineCC;
    }

    public int getEngineCC() { return engineCC; }

    @Override
    public void displayInfo() {
        System.out.print("Motorcycle: ");
        super.displayInfo();
        System.out.println("            Engine: " + engineCC + " cc");
    }

    @Override
    public double calculateMaintenanceCost() {
        return getAge() * 80.0 + engineCC * 0.2;   // cheaper per year, bigger engine costs more
    }
}
