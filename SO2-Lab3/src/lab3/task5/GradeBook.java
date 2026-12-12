package lab3.task5;

import lab3.task4.Student;

public class GradeBook {
    private GradingStrategy strategy;
    GradeBook(GradingStrategy s) { this.strategy = s; }
    void setStrategy(GradingStrategy s) { this.strategy = s; }   // runtime switch
    String grade(Student st, double percent) {
        return st.getFirstName() + " " + st.getLastName() + ": " + percent + "% -> "
                + strategy.convert(percent) + "  [" + strategy.name() + "]";
    }
}
