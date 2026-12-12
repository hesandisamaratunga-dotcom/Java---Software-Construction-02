/*Exercise 27. (Class: BookApp)
Define a class `Book` to represent book.
The class contains the title as well as the first and last names of the author as attributes.
Also, write a program that creates an object of the Book class,
initializes it, and prints the attributes to the console.

Sample output:
There is an object for the following book:
Horst Evers: “If I were you, I would love myself”*/

package classesandobjects;

public class BookApp {
    public static void main(String[] args) {

        Book book1 = new Book("The jungle Book", "Hezz", "Samarathunga");
        Book book2 = new Book("Ape Gama", "Martin", "Wickramasinghe");

        System.out.println(book1.getTitle() + " by " + book1.getFirstName() + " " + book1.getLastName());
        System.out.println(book2.getTitle() + " by " + book2.getFirstName() + " " + book2.getLastName());

        //using setters
        book1.setTitle("Jangoo");
        System.out.println(book1.getTitle());

        book1.setFirstName("Bibika");
        System.out.println(book1.getFirstName());

        book1.setLastName("Bibikathunga");
        System.out.println(book1.getLastName());
    }
}
