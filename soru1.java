/*
 * QUESTION 1 - Generating Usernames from an Email Address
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
 * Three different usernames will be generated according to
 * the following rules:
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
 * A) Write a statement that uses the String method indexOf()
 *    to find the index of the first "." in email and assign
 *    it to a variable.
 *
 * B) Write another statement that uses the String method
 *    indexOf() to find the index of "@" in email and assign
 *    it to another variable.
 *
 * Write your answers below.
 */

public class soru1 {

    public static void main(String[] args) {

        String email = "joseph.martin@school.org";

        // Task A:
        // Task B:
    }
}

public class Main {
    public static void main(String[] args) {

        String email = "joseph.martin@school.org";

        // Task A: Find the index of the first "."
        int dotIndex = email.indexOf(".");

        // Task B: Find the index of "@"
        int atIndex = email.indexOf("@");

        // Print the results
        System.out.println(dotIndex);
        System.out.println(atIndex);
    }
}
