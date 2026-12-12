package lab3.task2;

/* Task 2: polymorphism.
   The array type is Vehicle, but the objects inside are a Car, a Motorcycle and a Truck.
   At runtime Java looks at the REAL object and runs ITS overridden method
   (dynamic binding). The loop doesn't need any if/else for the vehicle type. */

public class VehicleApp {

    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Car("Toyota", "Camry", 2020, 4),
                new Motorcycle("Honda", "CBR", 2021, 600),
                new Truck("Ford", "F-150", 2019, 1500),
                new Car("VW", "Golf", 2024, 5)
        };

        double total = 0;
        for (Vehicle v : vehicles) {
            v.displayInfo();                             // Car/Motorcycle/Truck version
            double cost = v.calculateMaintenanceCost();  // a different formula per type
            System.out.printf("            Maintenance: %.2f EUR%n", cost);
            total += cost;
        }
        System.out.printf("Total maintenance for %d vehicles: %.2f EUR%n", vehicles.length, total);

        // Vehicle v = new Vehicle("X", "Y", 2000);  -> compile error: Vehicle is abstract
    }
}
