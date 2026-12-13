package lab3;

import java.time.*;

/* Task 6: InputValidator = "check at the door".
   Every method checks ONE kind of input.
   Input OK    -> the method does nothing, the program continues.
   Input wrong -> the method THROWS an error, and the caller must deal with it.
   static = called on the class name: InputValidator.validateName("Anna"); */

public class InputValidator {

    // NAME: not empty, only letters (incl. umlauts), spaces and "-"
    // IllegalArgumentException = UNCHECKED: Java does not force a try/catch
    public static void validateName(String name) throws IllegalArgumentException {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        // matches(...) = "does the text follow this pattern?"  ("B3rnd" -> no, has a digit)
        if (!name.matches("[a-zA-ZäöüÄÖÜß\\s-]+"))
            throw new IllegalArgumentException("Name contains invalid characters: " + name);
    }

    // MATRICULATION NUMBER: must be 1001..999999
    // our own CHECKED exception -> the caller MUST catch it or write "throws"
    public static void validateMatriculationNumber(int number)
            throws InvalidMatriculationNumberException {
        if (number < 1001 || number > 999999)
            throw new InvalidMatriculationNumberException(
                "Matriculation number must be between 1001 and 999999 (was " + number + ")");
    }

    // DATE: must be a real date, not in the future, not before 1900
    public static void validateDate(int day, int month, int year) throws IllegalArgumentException {
        try {
            // LocalDate.of(...) itself throws DateTimeException for impossible dates (e.g. 31.2.)
            LocalDate d = LocalDate.of(year, month, day);
            if (d.isAfter(LocalDate.now()) || year < 1900)
                throw new IllegalArgumentException("Birth date out of range: " + d);
        } catch (DateTimeException e) {
            // catch Java's error and throw OUR clearer message instead
            throw new IllegalArgumentException("Invalid date: " + day + "." + month + "." + year);
        }
    }
}
