//Java Program to generate multiplication table

import java.util.Scanner;

public class MultiplicationTable {
        public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.println("Enter a Number:");
                int number = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Multiplication table for " + number + ":");
                for (int i = 1; i <= 12; i++) {
                        System.out.println(number + "x" + i + "=" + (number * i));
                }
                scanner.close();
        }
}