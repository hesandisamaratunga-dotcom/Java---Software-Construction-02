package lab3.task3;

public class AnimalApp {

    public static void main(String[] args) {
        Bird kiki = new Bird("Kiki", "Parrot", 3);
        Fish finn = new Fish("Finn", "Goldfish", 1);
        Duck erna = new Duck("Erna", 5);
        Dog rex = new Dog("Rex", 4);

        // 1) Polymorphism with the abstract class: one Animal array, every animal makes its own sound
        System.out.println("--- 1) All animals (type Animal) ---");
        Animal[] animals = {kiki, finn, erna, rex};
        for (Animal a : animals) {
            a.displayInfo();                    // concrete method from Animal
            a.makeSound();                      // abstract method, implemented in each subclass
        }

        // 2) instanceof checks which interfaces an object implements; then we cast to call the method
        System.out.println("--- 2) What can each animal do? (instanceof) ---");
        for (Animal a : animals) {
            if (a instanceof Flyable) {
                ((Flyable) a).fly();
            }
            if (a instanceof Swimmable) {
                ((Swimmable) a).swim();
            }
            if (!(a instanceof Flyable) && !(a instanceof Swimmable)) {
                System.out.println(a.getName() + " can neither fly nor swim.");
            }
        }

        // 3) Interface polymorphism: the interface is used as a type.
        //    The arrays hold very different animals; they only share the interface.
        System.out.println("--- 3) All Flyable objects ---");
        Flyable[] flyers = {kiki, erna};
        for (Flyable f : flyers) {
            f.fly();                            // getMaxAltitude: Kiki default 1000, Erna overridden 300
        }

        System.out.println("--- 4) All Swimmable objects ---");
        Swimmable[] swimmers = {finn, erna};
        for (Swimmable s : swimmers) {
            s.swim();
        }
        // The Duck "erna" is in all three arrays: Animal[], Flyable[] and Swimmable[]
    }
}
