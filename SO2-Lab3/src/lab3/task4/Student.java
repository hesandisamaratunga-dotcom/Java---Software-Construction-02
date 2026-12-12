package lab3.task4;

import lab3.task6.InputValidator;
import lab3.task6.InvalidMatriculationNumberException;

public class Student extends Person {
    private int matriculationNumber;
    private static int nextMatriculationNumber = 1001;

    public Student(String firstName, String lastName, int d, int m, int y) {
        super(firstName, lastName, d, m, y);
        this.matriculationNumber = nextMatriculationNumber++;
    }

    // used only when loading from file (keeps the stored number)
    private Student(int matric, String firstName, String lastName, int d, int m, int y) {
        super(firstName, lastName, d, m, y);
        this.matriculationNumber = matric;
        if (matric >= nextMatriculationNumber) nextMatriculationNumber = matric + 1;
    }

    public static Student restore(int matric, String f, String l, int d, int m, int y)
            throws InvalidMatriculationNumberException {
        InputValidator.validateMatriculationNumber(matric);
        return new Student(matric, f, l, d, m, y);
    }

    public int getMatriculationNumber() { return matriculationNumber; }
    public void setMatriculationNumber(int n) throws InvalidMatriculationNumberException {
        InputValidator.validateMatriculationNumber(n);
        this.matriculationNumber = n;
    }

    @Override
    public String toString() { return "[" + matriculationNumber + "] " + super.toString(); }
}
