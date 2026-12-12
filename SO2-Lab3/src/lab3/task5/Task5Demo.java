package lab3.task5;

import lab3.task4.Student;
import lab3.task6.StudentManagementException;
import lab3.task4.StudentRegistry;

public class Task5Demo {

    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();

        // Observer: the registry only knows the interface, not the classes
        registry.addObserver(new ConsoleNotifier());
        registry.addObserver(new StudentObserver() {
            public void onStudentAdded(Student s)    { System.out.println("  [Audit] add "    + s.getLastName()); }
            public void onStudentRemoved(Student s)  { System.out.println("  [Audit] remove " + s.getLastName()); }
            public void onStudentModified(Student s) { System.out.println("  [Audit] modify " + s.getLastName()); }
        });

        try {
            System.out.println("--- Factory ---");
            registry.addStudent((Student) PersonFactory.createPerson("student", "Anna", "Schmidt", 12, 3, 2003));
            registry.addStudent((Student) PersonFactory.createPerson("student", "Bernd", "Meier", 5, 11, 2001));
            registry.addStudent((Student) PersonFactory.createPerson("student", "Clara", "Albrecht", 23, 7, 1999));
            System.out.println(PersonFactory.createPerson("professor", "Hans", "Weber", 4, 4, 1970));
            System.out.println(PersonFactory.createPerson("staff", "Eva", "Braun", 9, 9, 1985));
            System.out.println(CourseFactory.createCourse("lecture", "SO2", 5).describe());
            System.out.println(CourseFactory.createCourse("lab", "SO2 Lab", 2).describe());
            System.out.println(CourseFactory.createCourse("seminar", "Java Patterns", 3).describe());

            System.out.println("--- Observer: modify and remove ---");
            registry.renameStudent(1001, "Anna-Lena", "Schmidt");
            registry.removeStudent(1003);

            System.out.println("--- Strategy: switch at runtime ---");
            Student anna = registry.findByMatriculationNumber(1001);
            GradeBook book = new GradeBook(new GermanGrading());
            System.out.println(book.grade(anna, 83.5));
            book.setStrategy(new EctsGrading());
            System.out.println(book.grade(anna, 83.5));
            book.setStrategy(new PassFailGrading());
            System.out.println(book.grade(anna, 83.5));
        } catch (StudentManagementException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            PersonFactory.createPerson("alien", "X", "Y", 1, 1, 2000);
        } catch (IllegalArgumentException e) {
            System.out.println("Factory error: " + e.getMessage());
        }
    }
}
