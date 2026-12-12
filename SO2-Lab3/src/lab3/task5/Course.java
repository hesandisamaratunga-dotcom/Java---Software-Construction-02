package lab3.task5;

public abstract class Course {
    protected String title; protected int ects;
    Course(String title, int ects) { this.title = title; this.ects = ects; }
    abstract String describe();
}

class Lecture extends Course {
    Lecture(String t, int e) { super(t, e); }
    String describe() { return "Lecture '" + title + "' (" + ects + " ECTS) - frontal teaching"; }
}

class Lab extends Course {
    Lab(String t, int e) { super(t, e); }
    String describe() { return "Lab '" + title + "' (" + ects + " ECTS) - practical exercises"; }
}

class Seminar extends Course {
    Seminar(String t, int e) { super(t, e); }
    String describe() { return "Seminar '" + title + "' (" + ects + " ECTS) - presentations & discussion"; }
}
