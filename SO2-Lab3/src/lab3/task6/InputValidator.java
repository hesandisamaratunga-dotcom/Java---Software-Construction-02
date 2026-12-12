package lab3.task6;

import java.time.*;

public class InputValidator {
    public static void validateName(String name) throws IllegalArgumentException {
        if (name == null || name.trim().isEmpty())
            throw new IllegalArgumentException("Name cannot be empty");
        if (!name.matches("[a-zA-ZäöüÄÖÜß\\s-]+"))
            throw new IllegalArgumentException("Name contains invalid characters: " + name);
    }

    public static void validateMatriculationNumber(int number)
            throws InvalidMatriculationNumberException {
        if (number < 1001 || number > 999999)
            throw new InvalidMatriculationNumberException(
                "Matriculation number must be between 1001 and 999999 (was " + number + ")");
    }

    public static void validateDate(int day, int month, int year) throws IllegalArgumentException {
        try {
            LocalDate d = LocalDate.of(year, month, day);
            if (d.isAfter(LocalDate.now()) || year < 1900)
                throw new IllegalArgumentException("Birth date out of range: " + d);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Invalid date: " + day + "." + month + "." + year);
        }
    }
}
