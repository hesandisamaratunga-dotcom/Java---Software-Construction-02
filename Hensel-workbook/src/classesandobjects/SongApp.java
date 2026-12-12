/*Exercise 28. (Class: SongApp)
Define a class `Song` to represent a song.
Like the `Book` class from Exercise 27, it contains a full name (artist) and a title.
Unlike the Book class, however, the name should not be stored in two variables of type String,
but rather in an object of type Person from Exercise 26.
Write a program that creates and initializes objects of the Song class
and prints their attributes to the console.

Playlist :
Isobel (Dido Armstrong)
I shall believe (Sheryl Crow)

Exercise 31 (SongApp)

Extend the class Song from Exercise 28 with the following methods (Fig. 3.2):

a constructor that receives a Person object (as in Exercise 30) and the title
a constructor that receives the first name, the last name and the title
getters for the attributes of type Person and String

Change the program so that both constructors are used to create objects,
and the attributes are read only through the methods getTitle() and getFullName().


Exercise 32 (Class: SongApp)

Change the second constructor of the class Song from Exercise 31
so that it calls the first constructor to create an object.
*/

package classesandobjects;

public class SongApp {
    public static void main(String[] args) {

        Person person1 = new Person("Katy", "Perry");
        //Person person2 = new Person("Maroon", "5");

        Song song1 = new Song("Thousand Years", person1);
        Song song2 = new Song("Hezz", "Samarathunga", "Memories");

        System.out.println("---playlist---");
        System.out.println(song1.getTitle() + " (" + song1.getArtist().getFullName() + ")");
        System.out.println(song2.getTitle() + " (" + song2.getArtist().getFullName() + ")");

    }
}
