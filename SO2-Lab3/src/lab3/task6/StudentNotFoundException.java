package lab3.task6;

public class StudentNotFoundException extends StudentManagementException {
    public StudentNotFoundException(int matric) {
        super("Student with matriculation number " + matric + " not found");
    }
}
