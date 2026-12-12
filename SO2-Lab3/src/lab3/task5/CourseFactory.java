package lab3.task5;

public abstract class CourseFactory {
    public static Course createCourse(String type, String title, int ects) {
        switch (type.toLowerCase()) {
            case "lecture": return new Lecture(title, ects);
            case "lab":     return new Lab(title, ects);
            case "seminar": return new Seminar(title, ects);
            default: throw new IllegalArgumentException("Unknown course type: " + type);
        }
    }
}
