package lab3.task1;

/* Task 1: Student is the child class (subclass).
   "extends Person" = a Student IS A Person: it inherits all fields and methods of Person
   and only adds what is new, the matriculation number. */

public class Student extends Person {

    private int matriculationNumber;                    // private: only reachable via getter/setter
    private static int nextMatriculationNumber = 1001;  // static: shared by all students

    public Student(String firstName, String lastName, int day, int month, int year) {
        super(firstName, lastName, day, month, year);   // 1) super(...) calls the parent's constructor
        matriculationNumber = nextMatriculationNumber;  // 2) give this student the next free number
        nextMatriculationNumber++;                      // 3) the next student gets number + 1
    }

    public int getMatriculationNumber() {
        return matriculationNumber;
    }

    public void setMatriculationNumber(int matriculationNumber) {
        if (matriculationNumber >= 1001) {
            this.matriculationNumber = matriculationNumber;
        } else {
            System.out.println("Invalid matriculation number! Must be 1001 or higher.");
        }
    }

    // Overrides toString() of Person and reuses it with super.toString()
    //super.toString() calls a parent's method.
    @Override
    public String toString() {
        return "Matr.-No. " + matriculationNumber + " | " + super.toString();
    }
}
