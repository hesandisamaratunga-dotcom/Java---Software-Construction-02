package lab3;

public class Professor extends Person {
    public Professor(String f, String l, int d, int m, int y) { super(f, l, d, m, y); }
    @Override public String toString() { return "Prof. " + super.toString(); }
}
