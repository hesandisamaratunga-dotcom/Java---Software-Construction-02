package classesandobjects;

public class Member {
    private Person person;
    private int id;
    private static int lastId;

    //constructor
    public Member(String firstName, String surName) {
        person = new Person(firstName, surName);
        lastId++;
        id = lastId;
    }

    //Getters
    public String getFirstName(){
        return person.getFirstName();
    }

    public String getSurname(){
        return person.getLastName();
    }

    public int getId(){
        return id;
    }

    public static int getNumberMembers(){
        return lastId;
    }
}
