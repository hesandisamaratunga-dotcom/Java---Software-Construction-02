package lab3.task3;

/* One class, one superclass, two interfaces: "multiple inheritance" through interfaces.
   A Duck IS AN Animal, IS Flyable and IS Swimmable at the same time. */

public class Duck extends Animal implements Flyable, Swimmable {

    public Duck(String name, int age) {
        super(name, "Duck", age);               // species is always "Duck"
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Quack!");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying over the pond (max. " + getMaxAltitude() + " m).");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming on the water.");
    }

    // Overrides the default method of Flyable
    @Override
    public int getMaxAltitude() {
        return 300;
    }
}
