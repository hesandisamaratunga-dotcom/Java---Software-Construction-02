/*Exercise 9. (Class: PeriodSeconds) Write a program that outputs a duration
stored in a variable, expressed in seconds in the format hh:mm:ss (h: hours, m: minutes, s: seconds),
to the console. Note: The format specifier %02d formats an integer so that
it consists of at least two digits and is prefixed with a zero if necessary.

output:
A period of 3867 seconds corresponds to 1:04:27 hours .

 */


package firstapppackage;

public class PeriodSeconds {
    public static void main(String[] args) {

        int period = 3867;
        int ss = period % 60;
        int hh = period / 3600;
        int mm = (period % 3600) / 60;

        System.out.printf("A period of %d seconds corresponds to %d:%02d:%02d hours",period,hh,mm,ss);

    }
}
