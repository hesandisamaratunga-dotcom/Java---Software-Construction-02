package lab3.task3;

public class Fish extends Animal implements Swimmable {

    public Fish(String name, String species, int age) {
        super(name, species, age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Blub blub!");
    }

    @Override
    public void swim() {
        System.out.println(name + " is swimming under water.");
    }
}
