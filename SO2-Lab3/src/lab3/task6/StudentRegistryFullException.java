package lab3.task6;

public class StudentRegistryFullException extends StudentManagementException {
    public StudentRegistryFullException(int max) {
        super("Student registry is full. Maximum capacity: " + max);
    }
}
