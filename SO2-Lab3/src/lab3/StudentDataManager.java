package lab3;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

/* Task 6: StudentDataManager = saves students into FILES and loads them back.
   Why files? When the program ends, all objects are gone. A file keeps them.

   Every method follows the same plan:
   1. open the file inside try (...)   -> closed automatically (try-with-resources)
   2. write / read line by line
   3. log what happened
   4. if Java throws an IOException (file problem) -> wrap it in OUR
      DataPersistenceException and throw it to the caller ("exception propagation") */

public class StudentDataManager {
    private final Logger log = Logger.getInstance();      // the one shared Logger (singleton)

    // ---------- CSV ----------
    // CSV = "comma separated values": one student per line, e.g.  1001,Anna,Schmidt,12,3,2003

    // SAVE: write a header line, then one line per student
    public void saveToCsv(List<Student> students, String filename) throws DataPersistenceException {
        // FileWriter opens the file for writing (overwrites it); PrintWriter gives us println/printf
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("MatriculationNumber,FirstName,LastName,Day,Month,Year");    // header
            for (Student s : students)
                // %d = a number, %s = a text, %n = new line
                w.printf("%d,%s,%s,%d,%d,%d%n", s.getMatriculationNumber(), s.getFirstName(),
                         s.getLastName(), s.getDay(), s.getMonth(), s.getYear());
            log.info("Saved " + students.size() + " students to " + filename);
        } catch (IOException e) {
            log.error("Save failed: " + e.getMessage());
            // wrap Java's error in our own; "e" is kept as the cause
            throw new DataPersistenceException("Failed to save student data", e);
        }
    }

    // LOAD: read line by line; a BAD line is skipped, the rest still loads ("error recovery")
    public List<Student> loadFromCsv(String filename) throws DataPersistenceException {
        List<Student> students = new ArrayList<>();
        // BufferedReader lets us read one whole line with readLine()
        try (BufferedReader r = new BufferedReader(new FileReader(filename))) {
            String line = r.readLine();                  // skip header
            int lineNo = 1;
            // readLine() gives null at the end of the file -> loop stops
            while ((line = r.readLine()) != null) {
                lineNo++;
                // try/catch INSIDE the loop: one broken line does not stop the whole loading
                try {
                    students.add(parseStudentLine(line));
                } catch (IllegalArgumentException | InvalidMatriculationNumberException e) {
                    // "|" = catch either of the two errors here
                    log.warning("Skipping line " + lineNo + " (" + e.getMessage() + "): " + line);
                }
            }
            log.info("Loaded " + students.size() + " students from " + filename);
        } catch (IOException e) {
            // e.g. the file does not exist (FileNotFoundException is a kind of IOException)
            log.error("Load failed: " + e.getMessage());
            throw new DataPersistenceException("Failed to load student data", e);
        }
        return students;
    }

    // turns ONE text line into ONE Student (or throws an error if the line is broken)
    private Student parseStudentLine(String line) throws InvalidMatriculationNumberException {
        String[] p = line.split(",");                    // cut the line at every comma
        if (p.length != 6) throw new IllegalArgumentException("Invalid data format");
        try {
            // Integer.parseInt("1001") -> the number 1001; trim() removes spaces
            // Student.restore(...) also validates name, date and number
            return Student.restore(Integer.parseInt(p[0].trim()), p[1].trim(), p[2].trim(),
                    Integer.parseInt(p[3].trim()), Integer.parseInt(p[4].trim()),
                    Integer.parseInt(p[5].trim()));
        } catch (NumberFormatException e) {
            // parseInt("abc") fails -> report it as bad input
            throw new IllegalArgumentException("Number expected", e);
        }
    }

    // ---------- JSON (one object per line, no external library) ----------
    // JSON = another text format:  {"matriculationNumber":1001,"firstName":"Anna", ...}

    // SAVE as JSON: "[" , one {...} per student (comma between them), "]"
    public void saveToJson(List<Student> students, String filename) throws DataPersistenceException {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("[");
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                // \" = a quote sign inside the text; last student gets no comma at the end
                w.printf("  {\"matriculationNumber\":%d,\"firstName\":\"%s\",\"lastName\":\"%s\"," +
                         "\"day\":%d,\"month\":%d,\"year\":%d}%s%n",
                         s.getMatriculationNumber(), s.getFirstName(), s.getLastName(),
                         s.getDay(), s.getMonth(), s.getYear(), i < students.size() - 1 ? "," : "");
            }
            w.println("]");
            log.info("Saved " + students.size() + " students (JSON) to " + filename);
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to save JSON", e);
        }
    }

    // LOAD JSON: for every line with "{", pick out the  "name":value  pairs
    public List<Student> loadFromJson(String filename) throws DataPersistenceException {
        List<Student> students = new ArrayList<>();
        // Pattern = a search pattern that finds  "key":value  pairs in a line
        Pattern field = Pattern.compile("\"(\\w+)\"\\s*:\\s*(\"[^\"]*\"|\\d+)");
        try (BufferedReader r = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (!line.contains("{")) continue;       // skip "[" and "]" lines
                Map<String, String> m = new HashMap<>();  // key -> value, e.g. "firstName" -> "Anna"
                Matcher mt = field.matcher(line);
                while (mt.find()) m.put(mt.group(1), mt.group(2).replace("\"", ""));
                try {
                    students.add(Student.restore(
                        Integer.parseInt(m.get("matriculationNumber")), m.get("firstName"),
                        m.get("lastName"), Integer.parseInt(m.get("day")),
                        Integer.parseInt(m.get("month")), Integer.parseInt(m.get("year"))));
                } catch (RuntimeException | InvalidMatriculationNumberException e) {
                    // bad entry -> warn and skip, like in CSV
                    log.warning("Skipping bad JSON entry: " + line.trim());
                }
            }
            log.info("Loaded " + students.size() + " students (JSON) from " + filename);
        } catch (IOException e) {
            throw new DataPersistenceException("Failed to load JSON", e);
        }
        return students;
    }

    // ---------- Backup / Restore ----------
    // BACKUP: copy students.csv -> students.csv.bak  (REPLACE_EXISTING = overwrite an old backup)
    public void backup(String filename) throws DataPersistenceException {
        try {
            Files.copy(Paths.get(filename), Paths.get(filename + ".bak"), StandardCopyOption.REPLACE_EXISTING);
            log.info("Backup created: " + filename + ".bak");
        } catch (IOException e) {
            throw new DataPersistenceException("Backup failed", e);
        }
    }

    // RESTORE: copy it back: students.csv.bak -> students.csv
    public void restore(String filename) throws DataPersistenceException {
        try {
            Files.copy(Paths.get(filename + ".bak"), Paths.get(filename), StandardCopyOption.REPLACE_EXISTING);
            log.info("Restored " + filename + " from backup");
        } catch (IOException e) {
            throw new DataPersistenceException("Restore failed", e);
        }
    }
}
