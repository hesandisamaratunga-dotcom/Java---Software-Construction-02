package lab3.task1;

import java.util.Scanner;

/* Task 1: the menu program from Lab 2, now for students.
   MAX_ANZAHL is a constant (final): change this one number and the whole program
   (array size and menu numbers) scales, e.g. to 1_000_000 students. */

public class StudentManager {

    private static final int MAX_ANZAHL = 500;

    // Asks for the new name and date and changes it only if the three-year rule (Lab 2) is met
    public static void changeName(Student student, Scanner scanner) {
        System.out.print("New first name: ");
        String newFirstName = scanner.nextLine();
        System.out.print("New last name: ");
        String newLastName = scanner.nextLine();
        System.out.print("Valid from day: ");
        int newDay = scanner.nextInt();
        System.out.print("Valid from month: ");
        int newMonth = scanner.nextInt();
        System.out.print("Valid from year: ");
        int newYear = scanner.nextInt();

        int yearDifference = newYear - student.getYear();
        boolean allowed;
        if (yearDifference > 3) {
            allowed = true;
        } else if (yearDifference == 3) {
            // exactly three years: the month, and if equal the day, decides
            allowed = newMonth > student.getMonth()
                    || (newMonth == student.getMonth() && newDay >= student.getDay());
        } else {
            allowed = false;
        }

        if (allowed) {
            student.setFirstName(newFirstName);   // inherited from Person
            student.setLastName(newLastName);
            student.setDay(newDay);
            student.setMonth(newMonth);
            student.setYear(newYear);
            System.out.println("Name changed: " + student);
        } else {
            System.out.println("Error: A name can only be changed every three years. Nothing was changed.");
        }
    }

    // Reads the data of a new student and creates the object (gets the next matriculation number)
    public static Student readNewStudent(Scanner scanner) {
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Day: ");
        int day = scanner.nextInt();
        System.out.print("Month: ");
        int month = scanner.nextInt();
        System.out.print("Year: ");
        int year = scanner.nextInt();
        return new Student(firstName, lastName, day, month, year);
    }

    public static void main(String[] args) {
        System.out.println("Moin!");

        Student[] students = new Student[MAX_ANZAHL];
        int studentCount = 0;                       // how many places of the array are used

        students[studentCount++] = new Student("Lena", "Meyer", 15, 3, 2020);
        students[studentCount++] = new Student("Max", "Schmidt", 1, 7, 2023);
        students[studentCount++] = new Student("Ines", "Becker", 10, 9, 2025);

        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("1-" + studentCount + " = change name of this student, "
                    + (studentCount + 1) + "-" + MAX_ANZAHL + " = add a new student");
            System.out.print((MAX_ANZAHL + 1) + " = show all, " + (MAX_ANZAHL + 2)
                    + " = maximum number, 0 = exit: ");
            choice = scanner.nextInt();
            scanner.nextLine();                     // clears the rest of the line after nextInt()

            if (choice >= 1 && choice <= studentCount) {
                changeName(students[choice - 1], scanner);   // student 1 is at index 0
            } else if (choice > studentCount && choice <= MAX_ANZAHL) {
                students[studentCount] = readNewStudent(scanner);
                System.out.println("Added: " + students[studentCount]);
                studentCount++;
            } else if (choice == MAX_ANZAHL + 1) {
                for (int i = 0; i < studentCount; i++) {
                    System.out.println(students[i]);   // calls the overridden toString()
                }
                System.out.println("Stored students: " + studentCount
                        + ", Person objects created: " + Person.getPersonCount());
            } else if (choice == MAX_ANZAHL + 2) {
                System.out.println("Maximum number of students: " + MAX_ANZAHL);
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        }

        System.out.println("Goodbye!");
        scanner.close();
    }
}
