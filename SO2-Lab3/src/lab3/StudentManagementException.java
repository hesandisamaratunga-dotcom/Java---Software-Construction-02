package lab3;

/* Task 6: the PARENT of all our own errors ("the error family").
   extends Exception = CHECKED exception:
   Java forces every caller to either catch it (try/catch) or warn with "throws".
   Benefit: one "catch (StudentManagementException e)" catches ALL 4 children. */

public class StudentManagementException extends Exception {

    // only a message, e.g. "Student ... not found"
    public StudentManagementException(String message) { super(message); }

    // message + cause = the ORIGINAL error that started it (e.g. an IOException)
    public StudentManagementException(String message, Throwable cause) { super(message, cause); }
}
