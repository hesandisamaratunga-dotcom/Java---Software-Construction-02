package lab3.task5;

import lab3.task4.Person;

public class Staff extends Person {
    public Staff(String f, String l, int d, int m, int y) { super(f, l, d, m, y); }
    @Override public String toString() { return "Staff " + super.toString(); }
}
