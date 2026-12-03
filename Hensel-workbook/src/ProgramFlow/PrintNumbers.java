/*Problem 16. (Class: PrintNumbers)
 Print to the console, in ascending order, all numbers in the first line,
 all odd numbers in the second line, and all even numbers in the third line,
 for n ≤ 20 and n ∈ N.

 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20
 1 3 5 7 9 11 13 15 17 19
 2 4 6 8 10 12 14 16 18 20*/

package ProgramFlow;

public class PrintNumbers {

    public static void main(String[] args) {

        for (int i = 1; i <= 20; i++) {
            System.out.print(" " + i);
        }


        System.out.println();

        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.print(" " + i);
            }
        }

        System.out.println();

        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.print(" " + i);
            }
        }


    }
}
