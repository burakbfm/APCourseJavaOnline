package hafta2122;
public class pcmcq2 {
    public static void main(String[] args) {
        // JAVA PRACTICE QUESTIONS - 1 to 15
        // Choose one answer (A, B, C, or D) for each question.
        // Write the letter of your choice on the Answer line.
        // No calculator allowed.

        // ============================================================
        // QUESTION 1
        // ============================================================
        // Consider the following code segment.
        //
        // double a = 7;
        // int b = (int) (a / 2);
        // double c = (double) b / 2;
        // System.out.print(b);
        // System.out.print(" ");
        // System.out.print(c);
        //
        // What is printed as a result of executing the code segment?
        //
        // A) 3 1.0
        // B) 3 1.5
        // C) 3.5 1.5
        // D) 3.5 1.75

        // Answer: 


        // ============================================================
        // QUESTION 2
        // ============================================================
        // Assume that x is a double variable with a positive value.
        // Which of the following code segments can be used to round x
        // to the nearest integer and store the rounded value in the
        // variable result?
        //
        // A) int result = (int) x;
        // B) int result = (int) x + 0.5;
        // C) int result = (int) (x + 0.5);
        // D) int result = (int) x + (int) 0.5;

        // Answer: 


        // ============================================================
        // QUESTION 3
        // ============================================================
        // A store sells rope only in whole-foot increments. Given three
        // lengths of rope, in feet, the following code segment is intended
        // to display the minimum length of rope, in feet, that must be
        // purchased so that the rope is long enough to be cut into the
        // three lengths.
        //
        // For example, for lengths of 2.8 feet, 3 feet, and 5 feet, the
        // minimum length of rope that must be purchased is 11 feet. For
        // these values, the code segment should display 11. As another
        // example, for lengths of 1.1 feet, 3.2 feet, and 2 feet, the minimum
        // length of rope that must be purchased is 7 feet. For these values,
        // the code segment should display 7.
        //
        // In the following code segment, len1, len2, and len3 are properly
        // declared and initialized double variables representing the three
        // lengths of rope.
        //
        // double total = len1 + len2 + len3;
        // int minLength = (int) (total + 0.5);
        // System.out.print(minLength);
        //
        // Which of the following best describes the behavior of the code
        // segment?
        //
        // A) The code segment works as intended for all nonnegative values
        //    of len1, len2, and len3.
        // B) The code segment works as intended but only when the sum of the
        //    three lengths is an integer or the decimal part of the sum of
        //    the three lengths is greater than or equal to 0.5.
        // C) The code segment does not work as intended for some values of
        //    len1, len2, and len3 because these values must be cast to int
        //    before they are added together.
        // D) The code segment does not work as intended for some values of
        //    len1, len2, and len3 because minLength should be declared as a
        //    double and then cast to an int in the print statement.

        // Answer: 


        // ============================================================
        // QUESTION 4
        // ============================================================
        // Consider the following code segment.
        //
        // int x = 0;
        // x++;
        // x += 1;
        // x = x + 1;
        // x -= -1;
        // System.out.println(x);
        //
        // What is printed when the code segment is executed?
        //
        // A) 1
        // B) 2
        // C) 3
        // D) 4

        // Answer: 


        // ============================================================
        // QUESTION 5
        // ============================================================
        // Which of the following code segments can be used to print the
        // output 2526?
        //
        // A)
        // int val = 5;
        // val *= val;
        // System.out.print(val);
        // val++;
        // System.out.print(val);
        //
        // B)
        // int val = 5;
        // val *= val;
        // System.out.print(val);
        // val *= 1;
        // System.out.print(val);
        //
        // C)
        // int val = 5;
        // val += val;
        // System.out.print(val);
        // val++;
        // System.out.print(val);
        //
        // D)
        // int val = 5;
        // val += val;
        // System.out.print(val);
        // val *= 1;
        // System.out.print(val);

        // Answer: 


        // ============================================================
        // QUESTION 6
        // ============================================================
        // Consider the following code segment.
        //
        // int x = 0;              // line 1
        // x++;                    // line 2
        // System.out.print(x);    // line 3
        // x += 1;                 // line 4
        // System.out.print(x);    // line 5
        // x *= 2;                 // line 6
        // System.out.print(x);    // line 7
        // x *= 4;                 // line 8
        // System.out.print(x);    // line 9
        //
        // The code segment is intended to produce the following output.
        // The code segment does not work as intended.
        //
        // 1248
        //
        // Which of the following changes can be made so that the code
        // segment works as intended?
        //
        // A) Interchanging lines 2 and 4
        // B) Interchanging lines 6 and 8
        // C) Changing line 6 to x += 2;
        // D) Changing line 8 to x *= 2;

        // Answer: 


        // ============================================================
        // QUESTION 7
        // ============================================================
        // The following is an excerpt of a class specification that
        // appears in an API library.
        //
        // public class Vehicle
        //
        // The Vehicle class is used to create objects that represent vehicles.
        // The Vehicle class has make, model, and year variables that hold
        // information about the vehicle's characteristics.
        // The Vehicle constructor initializes a Vehicle object with the
        // given make, model, and year.
        // The getMake(), getModel(), and getYear() methods return information
        // about the vehicle.
        //
        // Based on the class specification, which of the following
        // descriptions is accurate?
        //
        // A) Vehicle objects are attributes of the variables make, model,
        //    and year.
        // B) Vehicle objects are behaviors of the variables make, model,
        //    and year.
        // C) The variables make, model, and year are attributes of Vehicle
        //    objects.
        // D) The variables make, model, and year are behaviors of Vehicle
        //    objects.

        // Answer: 


        // ============================================================
        // QUESTION 8
        // ============================================================
        // The following is an excerpt of a class specification that
        // appears in an API library.
        //
        // public class Robot
        //
        // A Robot specifies a robot that moves around a two-dimensional
        // coordinate grid.
        // The Robot class has xCoordinate and yCoordinate variables that
        // hold information about the robot's location on the grid.
        // The Robot constructor initializes a Robot object with the given
        // coordinates.
        // The move() and rotate() methods are used to modify the robot's
        // location on the grid.
        //
        // Based on the class specification, which of the following
        // descriptions is accurate?
        //
        // A) Robot objects are attributes of the methods move and rotate.
        // B) Robot objects are behaviors of the methods move and rotate.
        // C) The methods move and rotate represent attributes of Robot objects.
        // D) The methods move and rotate represent behaviors of Robot objects.

        // Answer: 


        // ============================================================
        // QUESTION 9
        // ============================================================
        // The following is an excerpt of a class specification that
        // appears in an API library.
        //
        // public class Parcel
        //
        // A Parcel class is used to create objects that represent the status
        // of packages that are delivered to customers.
        // The Parcel class has status and location variables that hold
        // information about a package's shipping status and location.
        // The Parcel constructor initializes a Parcel object with its
        // initial status and location.
        // The updateStatus() and updateLocation() methods are used to update
        // the status and location of a package.
        //
        // Based on the class specification, which of the following is a
        // true statement about Parcel objects?
        //
        // A) status and location are attributes; updateStatus and
        //    updateLocation are behaviors.
        // B) status and location are behaviors; updateStatus and
        //    updateLocation are attributes.
        // C) status and updateStatus are attributes; location and
        //    updateLocation are behaviors.
        // D) status and updateStatus are behaviors; location and
        //    updateLocation are attributes.

        // Answer: 


        // ============================================================
        // QUESTION 10
        // ============================================================
        // The following code segment appears in a method. In the code
        // segment, num1 and num2 are int variables. The method is intended
        // to print the sum of num1 and num2.
        //
        // int result = num1 + num2;
        // System.out.println(result);
        //
        // Which of the following preconditions for the method is most
        // appropriate to avoid an overflow error?
        //
        // A) /** Precondition: num1 and num2 are both positive. */
        //
        // B) /** Precondition: num1 is not equal to num2 */
        //
        // C) /** Preconditions: num1 is between Integer.MIN_VALUE
        //     *                 and Integer.MAX_VALUE, inclusive.
        //     *                 num2 is between Integer.MIN_VALUE
        //     *                 and Integer.MAX_VALUE, inclusive.
        //     */
        //
        // D) /** Precondition: (num1 + num2) is between Integer.MIN_VALUE
        //     *                and Integer.MAX_VALUE, inclusive.
        //     */

        // Answer: 


        // ============================================================
        // QUESTION 11
        // ============================================================
        // The following code segment appears in a method. In the code
        // segment, y is an int variable.
        //
        // int x = 5 / y;
        // System.out.println(x);
        //
        // Which of the following preconditions for the method is most
        // appropriate to avoid an ArithmeticException?
        //
        // A) /** Precondition: y is equal to 0. */
        // B) /** Precondition: y is less than 5. */
        // C) /** Precondition: y is not equal to 0. */
        // D) /** Precondition: y is not negative. */

        // Answer: 


        // ============================================================
        // QUESTION 12
        // ============================================================
        // The following code segment appears in a method. In the code
        // segment, x and y are double variables.
        //
        // double result = (x - y) / 2.0;
        // System.out.println(result);
        //
        // Which of the following preconditions for the method is most
        // appropriate to ensure that the value printed by the code segment
        // is always positive?
        //
        // A) /** Precondition: x and y are both positive. */
        // B) /** Precondition: x and y are both even. */
        // C) /** Precondition: x > y */
        // D) /** Precondition: x < y */

        // Answer: 


        // ============================================================
        // QUESTION 13
        // ============================================================
        // Consider the following descriptions of two methods that appear
        // in the same class.
        //
        // Method Signature:
        // public void methodA(int arg)
        // Explanation: Calls methodB with the value of arg * 10.
        //
        // Method Signature:
        // public void methodB(int arg)
        // Explanation: Displays the value of arg + 10.
        //
        // Consider the call methodA(4), which appears in a method in the
        // same class. What, if anything, is printed as a result of the
        // call methodA(4)?
        //
        // A) 40
        // B) 50
        // C) 140
        // D) Nothing is printed.

        // Answer: 


        // ============================================================
        // QUESTION 14
        // ============================================================
        // Consider the following description of method printValues.
        //
        // Method Signature:
        // public void printValues(int numTimes, int val)
        // Explanation: Prints the value of val a total of numTimes times,
        // then moves the cursor to a new line.
        //
        // Consider the following code segment, which appears in the same
        // class as printValues.
        //
        // printValues(2, 3);
        // printValues(4, 5);
        //
        // What is printed as a result of executing the code segment?
        //
        // A)
        // 222
        // 44444
        //
        // B)
        // 2222
        // 33333
        //
        // C)
        // 33
        // 5555
        //
        // D)
        // 44
        // 555

        // Answer: 


        // ============================================================
        // QUESTION 15
        // ============================================================
        // Consider the following description of method printSomething.
        //
        // Method Signature:
        // public void printSomething(int num, boolean val)
        // Explanation: Prints the value of val immediately followed by
        // the value of num - 1.
        //
        // Consider the following code segment, which appears in the same
        // class as printSomething.
        //
        // printSomething(1, true);
        // printSomething(2, true);
        //
        // What is printed as a result of executing the code segment?
        //
        // A) 0true1true
        // B) 1true2true
        // C) true0true1
        // D) true1true2

        // Answer: 
    }
}