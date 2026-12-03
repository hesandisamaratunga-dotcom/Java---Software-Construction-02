/*
Exercise 12. (Class: LeapYear)
February 29 exists only in leap years. A year is
a leap year if the year is divisible by 4, unless it has a divisor
100 but not 400. Write a program that checks whether a given
year is a leap year.*/

package ProgramFlow;

import java.util.Scanner;                    // 1. import (top of the file)

public class LeapYear {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);    // 2. create ONE object (inside main)
        System.out.println("Type the year :");
        int year = scanner.nextInt();                 // 3. call methods to read input

        if (((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0)) {
            System.out.println("A leap year");
        } else {
            System.out.println("Not a leap year");
        }

        scanner.close();

    }
}
