package lab3.task4;

import lab3.task6.StudentManagementException;

import java.util.*;

public class Task4Demo {

    public static void main(String[] args) {
        StudentRegistry registry = new StudentRegistry();
        try {
            registry.addStudent(new Student("Anna", "Schmidt", 12, 3, 2003));
            registry.addStudent(new Student("Bernd", "Meier", 5, 11, 2001));
            registry.addStudent(new Student("Clara", "Albrecht", 23, 7, 1999));
            registry.addStudent(new Student("David", "Zimmer", 1, 1, 2005));
        } catch (StudentManagementException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("--- sorted by name ---");
        print(registry.sortedBy(StudentRegistry.BY_NAME));
        System.out.println("--- sorted by matriculation number ---");
        print(registry.sortedBy(StudentRegistry.BY_MATRIC));
        System.out.println("--- sorted by age ---");
        print(registry.sortedBy(StudentRegistry.BY_AGE));

        System.out.println("--- partial name 'er' ---");
        print(registry.findByPartialName("er"));
        System.out.println("--- matriculation number 1002 to 1003 ---");
        print(registry.findByMatriculationRange(1002, 1003));
        System.out.println("--- older than 22 ---");
        print(registry.findOlderThan(22));
        System.out.println("--- younger than 22 ---");
        print(registry.findYoungerThan(22));

        // List / Set / Map
        System.out.println("List: insertion order = " + registry.getAll().get(0));
        System.out.println("Set:  1002 already used? " + registry.isNumberUsed(1002));
        try {
            System.out.println("Map:  student 1003 = " + registry.findByMatriculationNumber(1003));
            registry.addStudent(registry.getAll().get(0));   // same number again
        } catch (StudentManagementException e) {
            System.out.println("Duplicate prevented: " + e.getMessage());
        }
    }

    private static void print(List<Student> list) {
        list.forEach(s -> System.out.println("  " + s));
    }
}
