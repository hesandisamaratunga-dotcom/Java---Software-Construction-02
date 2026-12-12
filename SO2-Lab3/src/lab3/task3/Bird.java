package lab3.task3;

public class Bird extends Animal implements Flyable {

    public Bird(String name, String species, int age) {
        super(name, species, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Tweet tweet!");
    }

    @Override
    public void fly() {
        System.out.println(name + " is flying through the sky (max. " + getMaxAltitude() + " m).");
    }
    // getMaxAltitude() is not overridden: Bird uses the default 1000 m from Flyable
}
