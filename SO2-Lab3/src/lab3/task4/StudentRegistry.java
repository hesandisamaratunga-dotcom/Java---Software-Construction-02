package lab3.task4;

import lab3.task6.InvalidMatriculationNumberException;
import lab3.task6.StudentNotFoundException;
import lab3.task5.StudentObserver;
import lab3.task6.StudentRegistryFullException;

import java.util.*;
import java.util.function.*;

public class StudentRegistry {
    public static final int MAX_ANZAHL = 500;

    private final List<Student> students = new ArrayList<>();           // List: keeps insertion order
    private final Set<Integer> usedNumbers = new HashSet<>();           // Set : no duplicate matric numbers
    private final Map<Integer, Student> byNumber = new HashMap<>();     // Map : fast lookup by number
    private final List<StudentObserver> observers = new ArrayList<>();

    // ----- Observer (Task 5) -----
    public void addObserver(StudentObserver o) { observers.add(o); }
    private void notifyObservers(Consumer<StudentObserver> action) { observers.forEach(action); }

    // ----- basic operations -----
    public void addStudent(Student s)
            throws StudentRegistryFullException, InvalidMatriculationNumberException {
        // Task 6: custom exceptions for "full" and "duplicate"
        if (students.size() >= MAX_ANZAHL) throw new StudentRegistryFullException(MAX_ANZAHL);
        if (!usedNumbers.add(s.getMatriculationNumber()))      // add() returns false if duplicate
            throw new InvalidMatriculationNumberException(
                "Duplicate matriculation number: " + s.getMatriculationNumber());
        students.add(s);
        byNumber.put(s.getMatriculationNumber(), s);
        notifyObservers(o -> o.onStudentAdded(s));
    }

    public Student findByMatriculationNumber(int n) throws StudentNotFoundException {
        Student s = byNumber.get(n);
        if (s == null) throw new StudentNotFoundException(n);
        return s;
    }

    public void removeStudent(int n) throws StudentNotFoundException {
        Student s = findByMatriculationNumber(n);
        students.remove(s); usedNumbers.remove(n); byNumber.remove(n);
        notifyObservers(o -> o.onStudentRemoved(s));
    }

    public void renameStudent(int n, String first, String last) throws StudentNotFoundException {
        Student s = findByMatriculationNumber(n);
        s.setName(first, last);                       // may throw IllegalArgumentException
        notifyObservers(o -> o.onStudentModified(s));
    }

    public List<Student> getAll() { return new ArrayList<>(students); }
    public int size() { return students.size(); }
    public boolean isNumberUsed(int n) { return usedNumbers.contains(n); }   // Set lookup
    public void clear() { students.clear(); usedNumbers.clear(); byNumber.clear(); }

    // ----- generic sort (insertion sort, works with any Comparator) -----
    public static <T> void insertionSort(List<T> list, Comparator<? super T> cmp) {
        for (int i = 1; i < list.size(); i++) {
            T key = list.get(i);
            int j = i - 1;
            while (j >= 0 && cmp.compare(list.get(j), key) > 0) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // comparators (lambdas / method refs)
    public static final Comparator<Student> BY_NAME =
        (a, b) -> {
            int c = a.getLastName().compareToIgnoreCase(b.getLastName());
            return c != 0 ? c : a.getFirstName().compareToIgnoreCase(b.getFirstName());
        };
    public static final Comparator<Student> BY_MATRIC =
        (a, b) -> Integer.compare(a.getMatriculationNumber(), b.getMatriculationNumber());
    public static final Comparator<Student> BY_AGE =
        (a, b) -> Integer.compare(a.getAge(), b.getAge());

    public List<Student> sortedBy(Comparator<Student> cmp) {
        List<Student> copy = getAll();
        insertionSort(copy, cmp);
        return copy;
    }

    // ----- generic linear search with Predicate -----
    public static <T> List<T> search(List<T> list, Predicate<? super T> p) {
        List<T> result = new ArrayList<>();
        for (T t : list) if (p.test(t)) result.add(t);
        return result;
    }

    public List<Student> findByPartialName(String part) {
        String q = part.toLowerCase();
        return search(students, s -> (s.getFirstName() + " " + s.getLastName()).toLowerCase().contains(q));
    }
    public List<Student> findOlderThan(int age)   { return search(students, s -> s.getAge() > age); }
    public List<Student> findYoungerThan(int age) { return search(students, s -> s.getAge() < age); }

    // binary search on the list sorted by matric number
    public List<Student> findByMatriculationRange(int from, int to) {
        List<Student> sorted = sortedBy(BY_MATRIC);
        int lo = 0, hi = sorted.size();                 // lower bound: first element >= from
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (sorted.get(mid).getMatriculationNumber() < from) lo = mid + 1; else hi = mid;
        }
        List<Student> result = new ArrayList<>();
        for (int i = lo; i < sorted.size() && sorted.get(i).getMatriculationNumber() <= to; i++)
            result.add(sorted.get(i));
        return result;
    }
}
