/*Exercise 39. (Class: MemberApp)

Define a class `Member` to represent members of, for example, a club (Fig. 3.7):
▶The name is stored in an object of type Person, as described in Exercise 30.
▶The class has an attribute for the member number and a class variable that
contains the eighth member number to be assigned.
▶The class has a constructor to which the first and last names are passed.
▶The class has methods for returning the first name, last name, and member number.
▶There is a class method that returns the number of members to date.
*/

package classesandobjects;

public class MemberApp {
    public static void main(String[] args) {

        Member member1 = new Member("Hezz", "Samarathunga");
        Member member2 = new Member("Shehan", "Nimsara");

        System.out.println("We have " + Member.getNumberMembers() + " Members");

        System.out.println(member1.getFirstName() + " " + member1.getSurname() + " " + member1.getId());
        System.out.println(member2.getFirstName() + " " + member2.getSurname() + " " + member2.getId());

    }

}
