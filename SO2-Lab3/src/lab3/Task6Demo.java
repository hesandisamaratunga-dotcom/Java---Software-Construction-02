package lab3;

import java.io.*;
import java.util.*;

/* Task 6 demo: tests exceptions, validation, files and logging.
   It has 3 parts:
   1. input validation   -> wrong name, wrong number  -> 2 WARNINGs
   2. files              -> save, damage, load (skips bad lines), restore, missing file -> ERROR
   3. registry full      -> 501 students -> ERROR, then "finally" always runs */

public class Task6Demo {

    public static void main(String[] args) {
        Logger log = Logger.getInstance();           // the one Logger (singleton)
        log.setLogFile("lab3.log");                  // console AND file output

        StudentRegistry registry = new StudentRegistry();
        StudentDataManager dm = new StudentDataManager();

        // ---- 1. input validation ----
        // "B3rnd" has a digit -> validateName throws -> catch prints a WARNING, program continues
        try {
            InputValidator.validateName("B3rnd");
        } catch (IllegalArgumentException e) {
            log.warning("Validation: " + e.getMessage());   // e.getMessage() = the error text
        }
        // 5 is below 1001 -> our own checked exception
        try {
            InputValidator.validateMatriculationNumber(5);
        } catch (InvalidMatriculationNumberException e) {
            log.warning("Validation: " + e.getMessage());
        }

        // ---- 2. file I/O with error recovery ----
        // if ANY line in this try throws, Java jumps straight to the matching catch below
        try {
            registry.addStudent(new Student("Anna", "Schmidt", 12, 3, 2003));
            registry.addStudent(new Student("Bernd", "Meier", 5, 11, 2001));
            registry.addStudent(new Student("Clara", "Albrecht", 23, 7, 1999));

            dm.saveToCsv(registry.getAll(), "students.csv");      // 3 students -> CSV file
            dm.saveToJson(registry.getAll(), "students.json");    // same 3 -> JSON file
            dm.backup("students.csv");                            // copy -> students.csv.bak

            // damage the CSV on purpose: wrong format, impossible date, bad number
            // FileWriter(..., true) = add at the END of the file
            try (PrintWriter w = new PrintWriter(new FileWriter("students.csv", true))) {
                w.println("abc,Broken,Line");                     // only 3 parts   -> skipped
                w.println("2000,Max,Mustermann,31,2,2000");      // 31 February    -> skipped
                w.println("5,Too,Small,1,1,2000");               // number too small -> skipped
            }
            List<Student> loaded = dm.loadFromCsv("students.csv");   // bad lines are skipped
            System.out.println("Valid lines loaded: " + loaded.size());

            dm.restore("students.csv");                              // back to the clean file
            System.out.println("JSON load: " + dm.loadFromJson("students.json").size() + " students");

            dm.loadFromCsv("does_not_exist.csv");                    // -> DataPersistenceException
        // catch order: the most SPECIFIC error first, the general parent after it
        } catch (DataPersistenceException e) {
            // getCause() = the original Java error inside (here: FileNotFoundException)
            log.error(e.getMessage() + " (cause: " + e.getCause().getClass().getSimpleName() + ")");
        } catch (StudentManagementException e) {
            // any other error of our family (not found, full, invalid number)
            log.error(e.getMessage());
        } catch (IOException e) {
            // from the damaging step above (FileWriter)
            log.error("I/O: " + e.getMessage());
        }

        // ---- 3. registry full ----
        // loop runs 501 times (0..500), but only 500 fit -> the 501st add throws
        StudentRegistry full = new StudentRegistry();
        try {
            for (int i = 0; i <= StudentRegistry.MAX_ANZAHL; i++) {
                full.addStudent(new Student("Test", "User", 1, 1, 2000));
            }
        } catch (StudentManagementException e) {
            log.error(e.getMessage());               // StudentRegistryFullException
        } finally {
            // finally ALWAYS runs: with or without an error
            System.out.println("finally: registry size = " + full.size());
        }
    }
}
