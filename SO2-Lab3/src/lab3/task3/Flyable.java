package lab3.task3;

/* An interface is a contract: "whoever implements me promises to have these methods".
   It has no fields and no constructor. A class can implement MANY interfaces,
   but extend only ONE class. */

public interface Flyable {

    void fly();                                 // abstract: every Flyable must write it

    // default method: has a body, implementing classes MAY override it
    default int getMaxAltitude() {
        return 1000;
    }
}
