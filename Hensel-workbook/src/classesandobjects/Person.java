/*Classes and Objects

3.1 Variables

Exercise 26. (Class: PersonApp) Define a class Person to represent a person.
The class contains the first name and last name as attributes. Also, create a
program that creates and initializes two objects of type Person and prints their names to the console.

Sample output:
There are objects for these two people:
Marc Hensel
Dido Armstrong

Exercise 30. (Class: PersonApp) Extend the Person class from Exercise 26 with the following methods (Fig. 3.2):
▶ A constructor that takes the first name and last name as arguments
▶ Getter methods for the attributes
▶ A getFullName() method that returns the first and last names separated by a space
Modify the executable program so that the attributes are accessed exclusively via the constructor and the methods.
For the console output, use the getters for the first object and the getFullName() method for the second object.
*/

package classesandobjects;

public class Person {

    private String firstName;
    private String lastName;

    //constructor
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    //getter
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}
