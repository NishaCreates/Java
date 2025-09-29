package Task4;

import java.util.Scanner;

public class userInfo {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Name, Age, Email, address");
        String Name = sc.nextLine();
        int Age = sc.nextInt();
        sc.nextLine();  //clear the buffer
        String Email = sc.nextLine();
        //double Salary = sc.nextDouble();
        String address = sc.nextLine();
        System.out.println(Name);
        System.out.println(Age);
        System.out.println(Email);
        System.out.println(address);
        sc.close(); //close the scanner
  
        System.out.println("\nUser Information");
        System.out.println("Name: "+ Name);
        System.out.println("Age: "+ Age);
        System.out.println("Email: "+ Email);
        System.out.println("Address: "+ address);

           


    }
}
