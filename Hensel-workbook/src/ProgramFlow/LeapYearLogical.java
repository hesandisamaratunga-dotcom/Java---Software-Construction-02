/*Problem 13. (Class: LeapYearLogical) Find a solution to Problem 12 in which
no if statements are used to determine whether it is a leap year.*/

package ProgramFlow;

import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);    // 2. create ONE object (inside main)
        System.out.println("Type the year :");
        int year = scanner.nextInt();                 // 3. call methods to read input

        boolean isLeap = (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0));
        System.out.println("Leap Year " + isLeap);
    }
}
