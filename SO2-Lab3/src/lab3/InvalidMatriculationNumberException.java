package lab3;

/* Child 2: thrown when a matriculation number is outside 1001..999999
   (see InputValidator.validateMatriculationNumber). */

public class InvalidMatriculationNumberException extends StudentManagementException {
    public InvalidMatriculationNumberException(String message) { super(message); }
}
