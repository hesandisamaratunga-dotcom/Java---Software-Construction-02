package lab3.task1;

/* Task 1: Person is the parent class (superclass).
   The fields are now protected instead of private:
   protected = visible in this class, in subclasses (Student) and in the same package. */

public class Person {

    //fields
    protected String firstName;
    protected String lastName;
    protected int day, month, year;          // date of the last name change (same as Lab 2)

    // Class variable: one counter shared by all Person objects (Student objects count too)
    private static int personCount = 0;

    //constructor
    public Person(String firstName, String lastName, int day, int month, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.day = day;
        this.month = month;
        this.year = year;
        personCount++;
    }

    //getters
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public int getDay()   { return day; }
    public int getMonth() { return month; }
    public int getYear()  { return year; }

    //setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName)   { this.lastName = lastName; }
    public void setDay(int day)   { this.day = day; }
    public void setYear(int year) { this.year = year; }

    // Validation from Lab 2: month must be between 1 and 12
    public void setMonth(int month) {
        if (month >= 1 && month <= 12) {
            this.month = month;
        } else {
            System.out.println("Invalid month! Must be between 1-12.");
        }
    }

    public static int getPersonCount() { return personCount; }

    //override: Returns a readable string built from fields
    @Override
    public String toString() {
        return firstName + " " + lastName + " | name change date: " + day + "." + month + "." + year;
    }
}
