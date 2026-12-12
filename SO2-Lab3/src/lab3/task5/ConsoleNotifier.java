package lab3.task5;

import lab3.task4.Student;

public class ConsoleNotifier implements StudentObserver {
    public void onStudentAdded(Student s)    { System.out.println("  [Observer] added:    " + s); }
    public void onStudentRemoved(Student s)  { System.out.println("  [Observer] removed:  " + s); }
    public void onStudentModified(Student s) { System.out.println("  [Observer] modified: " + s); }
}
