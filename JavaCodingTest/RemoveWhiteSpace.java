
//Java program to remove all whitespaces from a string

import java.util.Scanner;

public class RemoveWhiteSpace {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the String:");
        String input = scanner.nextLine();

        String result = input.replaceAll("\\s+", "");
        System.out.println("String without whitespace:");
        System.out.println(result);

        scanner.close();

    }
}
