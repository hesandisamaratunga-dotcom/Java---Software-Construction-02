package lab3;

import java.time.*;

public class Person {
    protected String firstName;
    protected String lastName;
    protected int day, month, year;
    private static int personCount = 0;

    //Constructor
    public Person(String firstName, String lastName, int day, int month, int year) {
        //Checks at the door
        InputValidator.validateName(firstName);
        InputValidator.validateName(lastName);
        InputValidator.validateDate(day, month, year);
        this.firstName = firstName;
        this.lastName = lastName;
        this.day = day; this.month = month; this.year = year;
        personCount++;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public int getDay()   { return day; }
    public int getMonth() { return month; }
    public int getYear()  { return year; }
    public static int getPersonCount() { return personCount; }

    public void setName(String first, String last) {
        InputValidator.validateName(first);
        InputValidator.validateName(last);
        this.firstName = first; this.lastName = last;
    }

    public int getAge() {
        return Period.between(LocalDate.of(year, month, day), LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + " (" + day + "." + month + "." + year + ", age " + getAge() + ")";
    }
}
