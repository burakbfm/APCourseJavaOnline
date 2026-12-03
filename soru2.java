/*
 * QUESTION 2 (1b) - Extracting Names and Creating Username 1
 *
 * An email address is stored in a String variable named email.
 *
 * The email address consists of:
 *
 *     firstName.lastName@domain
 *
 * Assume that the email address is always stored in this
 * format and that the last name contains at least 3 characters.
 *
 * USERNAME RULES
 * ---------------------------------------------------------
 *
 * Username 1:
 * First name + "_" + Last name
 *
 * Username 2:
 * First character of the first name + "_" + Last name
 *
 * Username 3:
 * A randomly selected character from the first name
 * + "_"
 * + Three consecutive characters selected from a random
 *   position in the last name.
 *
 * EXAMPLE 1
 * ---------------------------------------------------------
 *
 * email = "joseph.martin@school.org"
 *
 * Username 1: joseph_martin
 * Username 2: j_martin
 * Username 3: s_art or p_tin (possible results)
 *
 * EXAMPLE 2
 * ---------------------------------------------------------
 *
 * email = "virginia.farmingham@school.net"
 *
 * Username 1: virginia_farmingham
 * Username 2: v_farmingham
 * Username 3: g_ham or i_arm (possible results)
 *
 * TASKS
 * ---------------------------------------------------------
 *
 * A) Write a statement that uses the String method substring()
 *    to extract the first name from email and assign it
 *    to a variable.
 *
 * B) Write another statement that uses the String method
 *    substring() to extract the last name from email and
 *    assign it to another variable.
 *
 * C) Use the results of these statements to create and
 *    assign the correct value to a String variable
 *    named username1.
 *
 * Write your answers below.
 */

public class Main {
    public static void main(String[] args) {

        String email = "joseph.martin@school.org";

        int dotIndex = email.indexOf(".");
        int atIndex = email.indexOf("@");

        // Task A:



        // Task B:



        // Task C:



    }
}

public class Main {
    public static void main(String[] args) {

        String email = "joseph.martin@school.org";

        int dotIndex = email.indexOf(".");
        int atIndex = email.indexOf("@");

        // Task A: Extract the first name
        String firstName = email.substring(0, dotIndex);

        // Task B: Extract the last name
        String lastName = email.substring(dotIndex + 1, atIndex);

        // Task C: Create Username 1
        String username1 = firstName + "_" + lastName;

        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(username1);
    }
}
