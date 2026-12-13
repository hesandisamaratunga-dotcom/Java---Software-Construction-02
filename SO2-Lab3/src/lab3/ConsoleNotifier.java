package lab3;

public class ConsoleNotifier implements StudentObserver {
    public void onStudentAdded(Student s)    { System.out.println("  [Observer] added:    " + s); }
    public void onStudentRemoved(Student s)  { System.out.println("  [Observer] removed:  " + s); }
    public void onStudentModified(Student s) { System.out.println("  [Observer] modified: " + s); }
}
