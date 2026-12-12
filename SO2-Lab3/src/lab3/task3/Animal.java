package lab3.task3;

/* Task 3: abstract base class of all animals.
   It has a concrete method (displayInfo, with a body) and an
   abstract method (makeSound, no body) that every animal must implement. */

public abstract class Animal {

    protected String name;
    protected String species;
    protected int age;

    public Animal(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    public String getName() { return name; }

    public void displayInfo() {
        System.out.println(name + " is a " + age + " year old " + species);
    }

    public abstract void makeSound();
}
