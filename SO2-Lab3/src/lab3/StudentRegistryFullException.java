package lab3;

/* Child 3: thrown when the registry already holds MAX_ANZAHL (500) students. */

public class StudentRegistryFullException extends StudentManagementException {
    public StudentRegistryFullException(int max) {
        super("Student registry is full. Maximum capacity: " + max);
    }
}
