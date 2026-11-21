/*Problem 14. (Class: MathCircle) In a program, declare variables for the radius
 of a circle and the mathematical constant π. Ensure that the value of the
 variable for π, once assigned, cannot be changed. Print the circumference
 U = 2πr and the area A = πr² of the circle to the console.
 If the radius is negative, an error message should be displayed.
 Check the output using selected radii.
 */

package ProgramFlow;

import java.util.Scanner;

public class MathCircle {
    public static void main(String[] args) {

        final double PI = Math.PI;

        System.out.println("What is the radius?");

        Scanner scanner = new Scanner(System.in);
        double radius = scanner.nextDouble();
        System.out.println("The entered radius is : " + radius);

        if (radius < 0) {
            System.out.println("Radius cannot be negative.");
        } else {
            double circumference = 2 * PI * radius;
            System.out.println("The ciircumference is : " + circumference);

            double area = PI * radius * radius;
            System.out.println("The area is :" + area);
        }


    }
}
