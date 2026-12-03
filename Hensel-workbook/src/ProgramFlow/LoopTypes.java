/* **Problem 15. **
(Class: LoopTypes) Calculate the sum of the numbers from 1 to 100 using
a) a for loop,
b) a while loop, and
c) a do/while loop.   */

package ProgramFlow;

public class LoopTypes {

    public static void main(String[] args) {

        int sum = 0;

        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println("Sum : " + sum);


        int sum1 = 0;
        int i = 1;

        while (i <= 100) {
            sum1 = sum1 + i;
            i++;
        }
        System.out.println("Sum1 : " + sum1);


        int j = 0;
        int sum2 = 0;
        do {
            sum2 = sum2 + j;
            j++;
        } while (j <= 100);

        System.out.println("Sum2 : " + sum2);
    }
}
