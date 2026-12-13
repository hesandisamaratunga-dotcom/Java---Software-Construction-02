package lab3;

/* Child 1: thrown when no student has this matriculation number.
   It's just a class that extends our parent error. */

public class StudentNotFoundException extends StudentManagementException {
    public StudentNotFoundException(int matric) {
        // super(...) = hand the error message up to the parent
        super("Student with matriculation number " + matric + " not found");
    }
}
