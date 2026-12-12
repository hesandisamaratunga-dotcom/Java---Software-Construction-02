package lab3.task6;

import lab3.task4.Student;
import lab3.task4.StudentRegistry;

import java.io.*;
import java.util.*;

public class Task6Demo {

    public static void main(String[] args) {
        Logger log = Logger.getInstance();
        log.setLogFile("lab3.log");                  // console AND file output

        StudentRegistry registry = new StudentRegistry();
        StudentDataManager dm = new StudentDataManager();

        // ---- input validation ----
        try {
            InputValidator.validateName("B3rnd");
        } catch (IllegalArgumentException e) {
            log.warning("Validation: " + e.getMessage());
        }
        try {
            InputValidator.validateMatriculationNumber(5);
        } catch (InvalidMatriculationNumberException e) {
            log.warning("Validation: " + e.getMessage());
        }

        // ---- file I/O with error recovery ----
        try {
            registry.addStudent(new Student("Anna", "Schmidt", 12, 3, 2003));
            registry.addStudent(new Student("Bernd", "Meier", 5, 11, 2001));
            registry.addStudent(new Student("Clara", "Albrecht", 23, 7, 1999));

            dm.saveToCsv(registry.getAll(), "students.csv");
            dm.saveToJson(registry.getAll(), "students.json");
            dm.backup("students.csv");

            // damage the CSV on purpose: wrong format, impossible date, bad number
            try (PrintWriter w = new PrintWriter(new FileWriter("students.csv", true))) {
                w.println("abc,Broken,Line");
                w.println("2000,Max,Mustermann,31,2,2000");
                w.println("5,Too,Small,1,1,2000");
            }
            List<Student> loaded = dm.loadFromCsv("students.csv");   // bad lines are skipped
            System.out.println("Valid lines loaded: " + loaded.size());

            dm.restore("students.csv");                              // back to the clean file
            System.out.println("JSON load: " + dm.loadFromJson("students.json").size() + " students");

            dm.loadFromCsv("does_not_exist.csv");                    // -> DataPersistenceException
        } catch (DataPersistenceException e) {
            log.error(e.getMessage() + " (cause: " + e.getCause().getClass().getSimpleName() + ")");
        } catch (StudentManagementException e) {
            log.error(e.getMessage());
        } catch (IOException e) {
            log.error("I/O: " + e.getMessage());
        }

        // ---- registry full ----
        StudentRegistry full = new StudentRegistry();
        try {
            for (int i = 0; i <= StudentRegistry.MAX_ANZAHL; i++) {
                full.addStudent(new Student("Test", "User", 1, 1, 2000));
            }
        } catch (StudentManagementException e) {
            log.error(e.getMessage());               // StudentRegistryFullException
        } finally {
            System.out.println("finally: registry size = " + full.size());
        }
    }
}
