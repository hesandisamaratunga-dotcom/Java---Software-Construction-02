package lab3.task3;

public class Dog extends Animal {               // no interface: a dog can't fly

    public Dog(String name, int age) {
        super(name, "Dog", age);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }
}
