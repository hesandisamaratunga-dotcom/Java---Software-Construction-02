package lab3;

public abstract class PersonFactory {
    public static Person createPerson(String type, String first, String last, int d, int m, int y) {
        switch (type.toLowerCase()) {
            case "student":   return new Student(first, last, d, m, y);
            case "professor": return new Professor(first, last, d, m, y);
            case "staff":     return new Staff(first, last, d, m, y);
            default: throw new IllegalArgumentException("Unknown person type: " + type);
        }
    }
}
