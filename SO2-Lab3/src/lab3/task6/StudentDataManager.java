package lab3.task6;

import lab3.task4.Student;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class StudentDataManager {
    private final Logger log = Logger.getInstance();

    // ---------- CSV ----------
    public void saveToCsv(List<Student> students, String filename) throws DataPersistenceException {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("MatriculationNumber,FirstName,LastName,Day,Month,Year");
            for (Student s : students)
                w.printf("%d,%s,%s,%d,%d,%d%n", s.getMatriculationNumber(), s.getFirstName(),
                         s.getLastName(), s.getDay(), s.getMonth(), s.getYear());
            log.info("Saved " + students.size() + " students to " + filename);
        } catch (IOException e) {
            log.error("Save failed: " + e.getMessage());
            throw new DataPersistenceException("Failed to save student data", e);
        }
    }

    public List<Student> loadFromCsv(String filename) throws DataPersistenceException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader(filename))) {
            String line = r.readLine();                  // skip header
            int lineNo = 1;
            while ((line = r.readLine()) != null) {
                lineNo++;
                try {
                    students.add(parseStudentLine(line));
                } catch (IllegalArgumentException | InvalidMatriculationNumberException e) {
                    log.warning("Skipping line " + lineNo + " (" + e.getMessage() + "): " + line);
                }
            }
            log.info("Loaded " + students.size() + " students from " + filename);
        } catch (IOException e) {
            log.error("Load failed: " + e.getMessage());
            throw new DataPersistenceException("Failed to load student data", e);
        }
        return students;
    }

    private Student parseStudentLine(String line) throws InvalidMatriculationNumberException {
        String[] p = line.split(",");
        if (p.length != 6) throw new IllegalArgumentException("Invalid data format");
        try {
            return Student.restore(Integer.parseInt(p[0].trim()), p[1].trim(), p[2].trim(),
                    Integer.parseInt(p[3].trim()), Integer.parseInt(p[4].trim()),
                    Integer.parseInt(p[5].trim()));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Number expected", e);
        }
    }

    // ---------- JSON (one object per line, no external library) ----------
    public void saveToJson(List<Student> students, String filename) throws DataPersistenceException {
        try (PrintWriter w = new PrintWriter(new FileWriter(filename))) {
            w.println("[");
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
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

    public List<Student> loadFromJson(String filename) throws DataPersistenceException {
        List<Student> students = new ArrayList<>();
        Pattern field = Pattern.compile("\"(\\w+)\"\\s*:\\s*(\"[^\"]*\"|\\d+)");
        try (BufferedReader r = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (!line.contains("{")) continue;
                Map<String, String> m = new HashMap<>();
                Matcher mt = field.matcher(line);
                while (mt.find()) m.put(mt.group(1), mt.group(2).replace("\"", ""));
                try {
                    students.add(Student.restore(
                        Integer.parseInt(m.get("matriculationNumber")), m.get("firstName"),
                        m.get("lastName"), Integer.parseInt(m.get("day")),
                        Integer.parseInt(m.get("month")), Integer.parseInt(m.get("year"))));
                } catch (RuntimeException | InvalidMatriculationNumberException e) {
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
    public void backup(String filename) throws DataPersistenceException {
        try {
            Files.copy(Paths.get(filename), Paths.get(filename + ".bak"), StandardCopyOption.REPLACE_EXISTING);
            log.info("Backup created: " + filename + ".bak");
        } catch (IOException e) {
            throw new DataPersistenceException("Backup failed", e);
        }
    }

    public void restore(String filename) throws DataPersistenceException {
        try {
            Files.copy(Paths.get(filename + ".bak"), Paths.get(filename), StandardCopyOption.REPLACE_EXISTING);
            log.info("Restored " + filename + " from backup");
        } catch (IOException e) {
            throw new DataPersistenceException("Restore failed", e);
        }
    }
}
