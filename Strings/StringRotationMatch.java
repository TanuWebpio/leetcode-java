/* Question String Rotation Check

Write a Java program that checks if one string is a rotation of another string.

Your program should:

Ask the user to input two strings.
Check if the second string is a rotation of the first string.
Print whether or not the second string is a rotation of the first string.
Sample Input
HelloWorld
WorldHello
Sample Output
The string 'WorldHello' is a rotation of 'HelloWorld'.*/
import java.util.Scanner;

public class StringRotationMatch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String s1 = scanner.nextLine();
        String s2 = scanner.nextLine();

        if ((s1.length() == s2.length()) && ((s1 + s1).contains(s2))) {
            System.out.println("The string '" + s2 + "' is a rotation of '" + s1 + "'.");
        }

        scanner.close();
    }
}