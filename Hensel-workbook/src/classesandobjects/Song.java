package classesandobjects;

public class Song {
    private String title;
    private Person artist;

    //constructor
    public Song(String title, Person artist) {
        this.title = title;
        this.artist = artist;
    }

    /*exercise 31
    //a constructor that receives the first name, the last name and the title
    public Song(String firstName, String lastName, String title) {
        this.title = title;
        this.artist = new Person(firstName, lastName);
    }
*/

    //exercise 32
    public Song(String firstName, String lastName, String title) {
        this(title, new Person(firstName, lastName));
    }

    //getters
    public String getTitle() {
        return title;
    }

    public Person getArtist() {
        return artist;
    }
}
