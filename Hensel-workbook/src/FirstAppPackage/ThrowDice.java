/*Exercise 11. (Class: ThrowDice) Let's play! More specifically, let's roll a dice.
Generate random rolls n ∈ N, where n ≤ 6, of a die using the following methods, and print
them to the console:
a) Generated random numbers are first scaled by a factor of 6 (i.e., 6.0 * Math.random()).
b) Generated random numbers are first scaled by 6000 (i.e., 6000.0 * Math.random()).
*/

package FirstAppPackage;

import java.util.Random;

public class ThrowDice {
    public static void main(String[] args) {
        Random rand = new Random();

        int roll = rand.nextInt(6) + 1;
        //generates a random number from 0-5. So to take it up by one int, we add 1.

        System.out.println("You rolled : " + roll);

    }
}
