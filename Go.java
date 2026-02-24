// -----------------------------------------
// Java Program: Go
// Purpose: Demonstrates basic output, 
//          escape sequences, variables, 
//          arithmetic operators, and formatting
// -----------------------------------------

public class Go {
    public static void main(String[] args) {

        // -------------------------
        // 1. Simple output
        // -------------------------
        // Prints a simple message to the console
        System.out.println("Am blessed");

        // -------------------------
        // 2. Using escape sequences
        // -------------------------
        // \n creates a new line
        // \" allows you to print double quotes inside a string
        System.out.println("I love Daisy\nSo so much\nShe is very beautiful");
        System.out.println("She blushed when I told her \"I LOVE YOU\"");

        // -------------------------
        // 3. Variables and Time Formatting
        // -------------------------
        int hour = 10;  // stores hours
        int min = 30;   // stores minutes

        // Print time using simple concatenation
        System.out.print("The time is, ");
        System.out.print(hour);
        System.out.print(":");

        // Update minutes
        min = 8;

        // %02d ensures minutes are displayed with 2 digits (e.g., 08)
        System.out.printf("%02d", min);

        System.out.print(" am\n");

        // -------------------------
        // 4. Arithmetic Operators
        // -------------------------
        // Calculate total minutes
        int totalMinutes = hour * 60 + min;
        System.out.println("The total minutes are: " + totalMinutes);

        // Another way using concatenation and println
        System.out.print("The total minutes are, ");
        System.out.println(totalMinutes);

        // -------------------------
        // 5. Division examples
        // -------------------------
        int cool = 90;
        System.out.println(cool / 20); // integer division (result is integer)

        double time = 90;
        System.out.println(time / 20); // double division (result is decimal)

        // -------------------------
        // 6. String concatenation with numbers
        // -------------------------
        // Java evaluates from left to right
        // 1 + 2 = 3, then "3Hello" + 1 = "3Hello1", then +2 = "3Hello12"
        System.out.println(1 + 2 + "Hello" + 1 + 2);

        // Here, "Hello" comes first, so numbers are treated as strings
        System.out.print("Hello" + 1 + 2); // prints "Hello12"
    }
}