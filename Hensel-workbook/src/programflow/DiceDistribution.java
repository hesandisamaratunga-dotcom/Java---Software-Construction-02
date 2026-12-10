/*Problem 19. (Class: DiceDistribution)
In Problem 11, we simulated the random rolls of a single die.
Now we want to check whether the numbers on the dice appear with roughly equal frequency.
Write a program that rolls the die k ∈ N times and prints both k and the percentage
distribution of the rolled numbers to the console.

Example output:*/

package programflow;

import java.util.Random;

public class DiceDistribution {
    public static void main(String[] args) {

        Random rand = new Random();

        //System.out.println("you rolled : " + roll);

        int num1 = 0, num2 = 0, num3 = 0, num4 = 0, num5 = 0, num6 = 0;
        double percentage1 = 0, percentage2 = 0, percentage3 = 0, percentage4 = 0, percentage5 = 0, percentage6 = 0;
        int N = 100;

        for (int i = 0; i < N; i++) {
            int roll = rand.nextInt(6) + 1;

            if (roll == 1)
                num1++;

            else if (roll == 2)
                num2++;

            else if (roll == 3)
                num3++;

            else if (roll == 4)
                num4++;

            else if (roll == 5)
                num5++;

            else if (roll == 6)
                num6++;


        }
        percentage1 = num1 * 100 / N;
        percentage2 = num2 * 100 / N;
        percentage3 = num3 * 100 / N;
        percentage4 = num4 * 100 / N;
        percentage5 = num5 * 100 / N;
        percentage6 = num6 * 100 / N;


        System.out.println("Number 1 was occured: " + num1 + " times. The percentage of occurance is: " + percentage1 + "%.");
        System.out.println("Number 2 was occured: " + num2 + " times. The percentage of occurance is: " + percentage2 + "%.");
        System.out.println("Number 3 was occured: " + num3 + " times. The percentage of occurance is: " + percentage3 + "%.");
        System.out.println("Number 4 was occured: " + num4 + " times. The percentage of occurance is: " + percentage4 + "%.");
        System.out.println("Number 5 was occured: " + num5 + " times. The percentage of occurance is: " + percentage5 + "%.");
        System.out.println("Number 6 was occured: " + num6 + " times. The percentage of occurance is: " + percentage6 + "%.");

        int total = num1 + num2 + num3 + num4 + num5 + num6;
        System.out.println("Total is: " + total);
    }
}
