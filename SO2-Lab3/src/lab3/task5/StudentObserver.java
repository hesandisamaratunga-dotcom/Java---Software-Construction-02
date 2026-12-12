package lab3.task5;

import lab3.task4.Student;

public interface StudentObserver {
    void onStudentAdded(Student student);
    void onStudentRemoved(Student student);
    void onStudentModified(Student student);
}
