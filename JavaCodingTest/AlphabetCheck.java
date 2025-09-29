//Java Program to check whether an Alpbhabet is Vowel or Consonent

import java.util.Scanner;

public class AlphabetCheck {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a single character:");

        char ch = scanner.next().toLowerCase().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'
                    ? "You entered a Vowel"
                    : "You entered a Consonant");
        }

        else {
            System.out.println("Error:Please enter a valid alphabet character");
        }
        scanner.close();
    }
}
